package com.elan.medical_application.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.elan.medical_application.dto.AppointmentRequest;
import com.elan.medical_application.dto.AppointmentResponse;
import com.elan.medical_application.enums.AppointmentStatus;
import com.elan.medical_application.model.Appointment;
import com.elan.medical_application.model.Doctor;
import com.elan.medical_application.model.Patient;
import com.elan.medical_application.repository.AppointmentRepository;
import com.elan.medical_application.repository.DoctorRepository;
import com.elan.medical_application.repository.PatientRepository;
import com.elan.medical_application.service.AppointmentService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    // 🔹 1️⃣ Book Appointment
    @Override
    public AppointmentResponse bookAppointment(AppointmentRequest request) {
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Appointment appointment = Appointment.builder()
                .doctor(doctor)
                .patient(patient)
                .appointmentDatetime(request.getAppointmentDatetime()) // ✅ use request, not appointment
                .reason(request.getReason())
                .status(AppointmentStatus.REQUESTED)
                .createdAt(LocalDateTime.now())
                .build();


        Appointment saved = appointmentRepository.save(appointment);

        return mapToResponse(saved);
    }

    // 🔹 2️⃣ Get Appointments by Patient
    @Override
    public List<AppointmentResponse> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId)
                .stream().map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 🔹 3️⃣ Get Appointments by Doctor
    @Override
    public List<AppointmentResponse> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId)
                .stream().map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 🔹 4️⃣ Update Appointment Status
    @Override
    public String updateAppointmentStatus(Long appointmentId, String status) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appointment.setStatus(AppointmentStatus.valueOf(status));
        appointmentRepository.save(appointment);

        return "Appointment status updated to: " + status;
    }

    // 🔹 5️⃣ Get All Appointments (Admin)
    @Override
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream().map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // 🧩 Mapper Method
    private AppointmentResponse mapToResponse(Appointment appointment) {
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatient().getId())
                .patientName(appointment.getPatient().getUser().getFullName())
                .doctorId(appointment.getDoctor().getId())
                .doctorName(appointment.getDoctor().getUser().getFullName())
                .appointmentDatetime(appointment.getAppointmentDatetime()) 
                .status(appointment.getStatus().name())
                .reason(appointment.getReason())
                .build();
    }


}
