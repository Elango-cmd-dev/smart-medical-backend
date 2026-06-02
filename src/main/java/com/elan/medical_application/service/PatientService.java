package com.elan.medical_application.service;

import java.util.List;
import com.elan.medical_application.dto.AppointmentRequest;
import com.elan.medical_application.dto.AppointmentResponse;
import com.elan.medical_application.dto.DoctorResponse;
import com.elan.medical_application.dto.PatientRequest;
import com.elan.medical_application.dto.PatientResponse;
import com.elan.medical_application.model.Prescription;

public interface PatientService {
    PatientResponse getProfile(String email);
    AppointmentResponse bookAppointment(String email, AppointmentRequest request);
    List<AppointmentResponse> getMyAppointments(String email);
    List<DoctorResponse> listAllDoctors();
    PatientResponse updateProfile(String email, PatientRequest request);
    AppointmentResponse getAppointmentById(String email, Long id);
    String cancelAppointment(String email, Long appointmentId);
    List<Prescription> getPrescriptions(String email);
}
