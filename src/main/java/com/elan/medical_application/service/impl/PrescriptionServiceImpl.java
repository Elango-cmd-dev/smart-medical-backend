package com.elan.medical_application.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.elan.medical_application.dto.PrescriptionItemResponse;
import com.elan.medical_application.dto.PrescriptionRequest;
import com.elan.medical_application.dto.PrescriptionResponse;
import com.elan.medical_application.model.Appointment;
import com.elan.medical_application.model.Doctor;
import com.elan.medical_application.model.Patient;
import com.elan.medical_application.model.Prescription;
import com.elan.medical_application.model.PrescriptionItem;
import com.elan.medical_application.repository.AppointmentRepository;
import com.elan.medical_application.repository.DoctorRepository;
import com.elan.medical_application.repository.PatientRepository;
import com.elan.medical_application.repository.PrescriptionRepository;
import com.elan.medical_application.service.PrescriptionService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    // ✅ 1. Doctor creates prescription for a patient (with appointmentId)
    @Override
    public PrescriptionResponse createPrescription(String doctorEmail, PrescriptionRequest request) {
        Doctor doctor = doctorRepository.findByUserEmail(doctorEmail)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Appointment appointment = null;
        if (request.getAppointmentId() != null) {
            appointment = appointmentRepository.findById(request.getAppointmentId())
                    .orElseThrow(() -> new RuntimeException("Appointment not found"));
        }

        Prescription prescription = new Prescription();
        prescription.setDoctor(doctor);
        prescription.setPatient(patient);
        prescription.setAppointment(appointment);
        prescription.setNotes(request.getNotes());

        // Optional: handle prescription items (if your model supports it)
        if (request.getItems() != null && !request.getItems().isEmpty()) {
            List<PrescriptionItem> items = request.getItems().stream().map(i -> {
                PrescriptionItem item = new PrescriptionItem();
                item.setMedicineName(i.getMedicineName());
                item.setDosage(i.getDosage());
                item.setDuration(i.getDuration());
                item.setPrescription(prescription);
                return item;
            }).collect(Collectors.toList());
            prescription.setItems(items);
        }

        Prescription saved = prescriptionRepository.save(prescription);
        return toResponse(saved);
    }

    // ✅ 2. Doctor views all prescriptions they’ve issued
    @Override
    public List<PrescriptionResponse> getDoctorPrescriptions(String doctorEmail) {
        Doctor doctor = doctorRepository.findByUserEmail(doctorEmail)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return prescriptionRepository.findByDoctorId(doctor.getId())
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ 3. Patient views all prescriptions
    @Override
    public List<PrescriptionResponse> getPatientPrescriptions(String patientEmail) {
        Patient patient = patientRepository.findByUserEmail(patientEmail)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return prescriptionRepository.findByPatientId(patient.getId())
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ 4. Get single prescription details
    @Override
    public PrescriptionResponse getPrescriptionById(String email, Long id) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
        return toResponse(prescription);
    }

    // ✅ 5. Admin views all prescriptions
    @Override
    public List<PrescriptionResponse> getAllPrescriptions() {
        return prescriptionRepository.findAll()
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ 6. Admin deletes prescription
    @Override
    public String deletePrescription(Long id) {
        if (!prescriptionRepository.existsById(id)) {
            throw new RuntimeException("Prescription not found");
        }
        prescriptionRepository.deleteById(id);
        return "Prescription deleted successfully.";
    }

    // 🧠 Helper: Entity → DTO
    private PrescriptionResponse toResponse(Prescription entity) {
        PrescriptionResponse response = new PrescriptionResponse();
        response.setId(entity.getId());

        if (entity.getAppointment() != null) {
            response.setAppointmentId(entity.getAppointment().getId());
        }

        if (entity.getDoctor() != null && entity.getDoctor().getUser() != null) {
            response.setDoctorId(entity.getDoctor().getId());
            response.setDoctorName(entity.getDoctor().getUser().getFullName());
        }

        if (entity.getPatient() != null && entity.getPatient().getUser() != null) {
            response.setPatientId(entity.getPatient().getId());
            response.setPatientName(entity.getPatient().getUser().getFullName());
        }

        response.setNotes(entity.getNotes());
        response.setCreatedAt(entity.getCreatedAt());

        if (entity.getItems() != null && !entity.getItems().isEmpty()) {
            List<PrescriptionItemResponse> items = entity.getItems().stream().map(item -> {
                PrescriptionItemResponse dto = new PrescriptionItemResponse();
                dto.setMedicineName(item.getMedicineName());
                dto.setDosage(item.getDosage());
                dto.setDuration(item.getDuration());
                return dto;
            }).collect(Collectors.toList());
            response.setItems(items);
        }

        return response;
    }
}
