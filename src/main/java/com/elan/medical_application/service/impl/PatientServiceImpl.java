package com.elan.medical_application.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.elan.medical_application.dto.AppointmentRequest;
import com.elan.medical_application.dto.AppointmentResponse;
import com.elan.medical_application.dto.DoctorResponse;
import com.elan.medical_application.dto.PatientRequest;
import com.elan.medical_application.dto.PatientResponse;
import com.elan.medical_application.enums.AppointmentStatus;
import com.elan.medical_application.model.Appointment;
import com.elan.medical_application.model.Doctor;
import com.elan.medical_application.model.Patient;
import com.elan.medical_application.model.Prescription;
import com.elan.medical_application.model.User;
import com.elan.medical_application.repository.AppointmentRepository;
import com.elan.medical_application.repository.DoctorRepository;
import com.elan.medical_application.repository.PatientRepository;
import com.elan.medical_application.repository.PrescriptionRepository;
import com.elan.medical_application.repository.UserRepository;
import com.elan.medical_application.service.PatientService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final PrescriptionRepository prescriptionRepository;

    @Override
    public PatientResponse getProfile(String email) {
        Patient patient = patientRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return mapPatientToResponse(patient);
    }

    @Override
    public AppointmentResponse bookAppointment(String email, AppointmentRequest request) {
        Patient patient = patientRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        LocalDateTime appointmentTime = request.getAppointmentDatetime();

        Appointment appointment = Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .appointmentDatetime(appointmentTime)
                .reason(request.getReason())
                .status(AppointmentStatus.REQUESTED)
                .createdAt(LocalDateTime.now())
                .build();

        appointmentRepository.save(appointment);
        // TODO: send appointment confirmation email/notification

        return mapAppointmentToResponse(appointment);
    }

    @Override
    public List<AppointmentResponse> getMyAppointments(String email) {
        Patient patient = patientRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return appointmentRepository.findByPatientId(patient.getId())
                .stream()
                .map(this::mapAppointmentToResponse)
                .toList();
    }

    @Override
    public List<DoctorResponse> listAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(this::mapDoctorToResponse)
                .toList();
    }

    // ------------------ Mapping Methods ------------------
    private PatientResponse mapPatientToResponse(Patient patient) {    
    	return PatientResponse.builder()
    	        .id(patient.getId())
    	        .fullName(patient.getUser().getFullName())
    	        .email(patient.getUser().getEmail())
    	        .phone(patient.getUser().getPhone())
    	        .address(patient.getAddress())
    	        .gender(patient.getGender() != null ? patient.getGender().name() : null)
    	        .dob(patient.getDob()) // no formatting needed
    	        .build();

    }

    private AppointmentResponse mapAppointmentToResponse(Appointment appointment) {
    	
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .doctorName(appointment.getDoctor().getUser().getFullName())
                .patientName(appointment.getPatient().getUser().getFullName())
                .appointmentDatetime(appointment.getAppointmentDatetime()) 
                .status(appointment.getStatus().name())
                .reason(appointment.getReason())
                .build();
    }

    private DoctorResponse mapDoctorToResponse(Doctor doctor) {
        return DoctorResponse.builder()
                .id(doctor.getId())
                .fullName(doctor.getUser().getFullName())
                .email(doctor.getUser().getEmail())
                .phone(doctor.getUser().getPhone())
                .specialization(doctor.getSpecialization())
                .qualifications(doctor.getQualifications())
                .experienceYears(doctor.getExperienceYears())
                .clinicAddress(doctor.getClinicAddress())
                .consultationFee(doctor.getConsultationFee())
                .build();
    }

	@Override
	public PatientResponse updateProfile(String email, PatientRequest request) {
		Patient patient = patientRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        // Update User info
        User user = patient.getUser();
        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        userRepository.save(user);

        // Update Patient-specific info
        patient.setAddress(request.getAddress());
        patientRepository.save(patient);

        return PatientResponse.builder()
                .id(patient.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .address(patient.getAddress())
                .build();
	}

	@Override
	public AppointmentResponse getAppointmentById(String email, Long id) {
		 Appointment appointment = appointmentRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Appointment not found"));
	        if (!appointment.getPatient().getUser().getEmail().equals(email)) {
	            throw new RuntimeException("Access denied!");
	        }
	        return AppointmentResponse.builder()
	                .id(appointment.getId())
	                .doctorName(appointment.getDoctor().getUser().getFullName())
	                .appointmentDatetime(appointment.getAppointmentDatetime())
	                .status(appointment.getStatus().toString())
	                .reason(appointment.getReason())
	                .build();
	}

	@Override
	public String cancelAppointment(String email, Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        if (!appointment.getPatient().getUser().getEmail().equals(email)) {
            throw new RuntimeException("Access denied!");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
        return "Appointment cancelled successfully!";
	}

	@Override
	public List<Prescription> getPrescriptions(String email) {
        Patient patient = patientRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return prescriptionRepository.findByPatient(patient);
    }
}

