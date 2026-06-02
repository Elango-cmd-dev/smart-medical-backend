package com.elan.medical_application.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elan.medical_application.dto.DoctorAvailabilityRequest;
import com.elan.medical_application.dto.DoctorRequest;
import com.elan.medical_application.dto.DoctorResponse;
import com.elan.medical_application.model.DoctorAvailability;
import com.elan.medical_application.security.JwtTokenProvider;
import com.elan.medical_application.service.DoctorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;
    private final JwtTokenProvider jwtTokenProvider;

    @GetMapping("/me")
    public ResponseEntity<DoctorResponse> getProfile(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        String email = jwtTokenProvider.getUsernameFromJwt(token);
        return ResponseEntity.ok(doctorService.getDoctorProfile(email));
    }

    @PutMapping("/me")
    public ResponseEntity<DoctorResponse> updateProfile(@RequestHeader("Authorization") String authHeader,
                                                        @RequestBody DoctorRequest request) {
        String token = authHeader.substring(7);
        String email = jwtTokenProvider.getUsernameFromJwt(token);
        return ResponseEntity.ok(doctorService.updateDoctorProfile(email, request));
    }

    @GetMapping("/availability")
    public ResponseEntity<List<DoctorAvailability>> getAvailability(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        String email = jwtTokenProvider.getUsernameFromJwt(token);
        return ResponseEntity.ok(doctorService.getAvailability(email));
    }

    @PostMapping("/availability")
    public ResponseEntity<DoctorAvailability> addAvailability(@RequestHeader("Authorization") String authHeader,
                                                              @RequestBody DoctorAvailabilityRequest request) {
        String token = authHeader.substring(7);
        String email = jwtTokenProvider.getUsernameFromJwt(token);
        return ResponseEntity.ok(doctorService.addAvailability(email, request));
    }
}

