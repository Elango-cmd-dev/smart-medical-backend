package com.elan.medical_application.service;

import java.util.List;
import com.elan.medical_application.dto.DoctorAvailabilityRequest;
import com.elan.medical_application.dto.DoctorRequest;
import com.elan.medical_application.dto.DoctorResponse;
import com.elan.medical_application.model.DoctorAvailability;

public interface DoctorService {
    DoctorResponse getDoctorProfile(String email);
    DoctorResponse updateDoctorProfile(String email, DoctorRequest request);
    List<DoctorAvailability> getAvailability(String email);
    DoctorAvailability addAvailability(String email, DoctorAvailabilityRequest request);
}
