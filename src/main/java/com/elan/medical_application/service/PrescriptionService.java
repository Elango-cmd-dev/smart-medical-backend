package com.elan.medical_application.service;

import java.util.List;
import com.elan.medical_application.dto.PrescriptionRequest;
import com.elan.medical_application.dto.PrescriptionResponse;

public interface PrescriptionService {
    PrescriptionResponse createPrescription(String doctorEmail, PrescriptionRequest request);
    List<PrescriptionResponse> getDoctorPrescriptions(String doctorEmail);
    List<PrescriptionResponse> getPatientPrescriptions(String patientEmail);
    PrescriptionResponse getPrescriptionById(String email, Long id);
    List<PrescriptionResponse> getAllPrescriptions();
    String deletePrescription(Long id);
}

