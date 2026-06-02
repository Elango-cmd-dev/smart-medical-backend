package com.elan.medical_application.service.impl;

import java.time.LocalTime;
import java.util.List;
import org.springframework.stereotype.Service;
import com.elan.medical_application.dto.DoctorAvailabilityRequest;
import com.elan.medical_application.dto.DoctorRequest;
import com.elan.medical_application.dto.DoctorResponse;
import com.elan.medical_application.enums.DayOfWeekEnum;
import com.elan.medical_application.model.Doctor;
import com.elan.medical_application.model.DoctorAvailability;
import com.elan.medical_application.repository.DoctorAvailabilityRepository;
import com.elan.medical_application.repository.DoctorRepository;
import com.elan.medical_application.repository.UserRepository;
import com.elan.medical_application.service.DoctorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DoctorAvailabilityRepository availabilityRepository;
    private final UserRepository userRepository;

    @Override
    public DoctorResponse getDoctorProfile(String email) {
        Doctor doctor = doctorRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return mapToResponse(doctor);
    }

    @Override
    public DoctorResponse updateDoctorProfile(String email, DoctorRequest request) {
        Doctor doctor = doctorRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualifications(request.getQualifications());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setClinicAddress(request.getClinicAddress());
        doctor.setConsultationFee(request.getConsultationFee());

        doctorRepository.save(doctor);
        return mapToResponse(doctor);
    }

    @Override
    public List<DoctorAvailability> getAvailability(String email) {
        Doctor doctor = doctorRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return availabilityRepository.findByDoctorId(doctor.getId());
    }

    @Override
    public DoctorAvailability addAvailability(String email, DoctorAvailabilityRequest request) {
        Doctor doctor = doctorRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        DoctorAvailability availability = DoctorAvailability.builder()
                .doctor(doctor)
                .dayOfWeek(DayOfWeekEnum.valueOf(request.getDayOfWeek().toUpperCase()))
                .startTime(LocalTime.parse(request.getStartTime()))
                .endTime(LocalTime.parse(request.getEndTime()))
                .build();

        return availabilityRepository.save(availability);
    }

    private DoctorResponse mapToResponse(Doctor doctor) {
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
}

