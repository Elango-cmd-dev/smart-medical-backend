package com.elan.medical_application.service;

import java.util.List;
import com.elan.medical_application.dto.AppointmentRequest;
import com.elan.medical_application.dto.AppointmentResponse;

public interface AppointmentService {
    AppointmentResponse bookAppointment(AppointmentRequest request);
    List<AppointmentResponse> getAppointmentsByPatient(Long patientId);
    List<AppointmentResponse> getAppointmentsByDoctor(Long doctorId);
    String updateAppointmentStatus(Long appointmentId, String status);
    List<AppointmentResponse> getAllAppointments();
}

