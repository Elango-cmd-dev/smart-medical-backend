package com.elan.medical_application.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elan.medical_application.dto.AppointmentRequest;
import com.elan.medical_application.dto.AppointmentResponse;
import com.elan.medical_application.dto.DoctorResponse;
import com.elan.medical_application.dto.PatientRequest;
import com.elan.medical_application.dto.PatientResponse;
import com.elan.medical_application.model.Prescription;
import com.elan.medical_application.security.JwtTokenProvider;
import com.elan.medical_application.service.PatientService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;
    private final JwtTokenProvider jwtTokenProvider;

    // ✅ 1. Get profile
    @GetMapping("/me")
    public ResponseEntity<PatientResponse> getProfile(@RequestHeader("Authorization") String authHeader) {
        String email = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(patientService.getProfile(email));
    }

    // ✅ 2. Update profile
    @PutMapping("/me")
    public ResponseEntity<PatientResponse> updateProfile(@RequestHeader("Authorization") String authHeader,
                                                         @RequestBody PatientRequest request) {
        String email = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(patientService.updateProfile(email, request));
    }

    // ✅ 3. View all appointments
    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponse>> getMyAppointments(@RequestHeader("Authorization") String authHeader) {
        String email = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(patientService.getMyAppointments(email));
    }

    // ✅ 4. View single appointment details
    @GetMapping("/appointments/{id}")
    public ResponseEntity<AppointmentResponse> getAppointmentDetails(@RequestHeader("Authorization") String authHeader,
                                                                     @PathVariable Long id) {
        String email = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(patientService.getAppointmentById(email, id));
    }

    // ✅ 5. Book new appointment
    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponse> bookAppointment(@RequestHeader("Authorization") String authHeader,
                                                               @RequestBody AppointmentRequest request) {
        String email = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(patientService.bookAppointment(email, request));
    }

    // ✅ 6. Cancel appointment
    @PutMapping("/appointments/{id}/cancel")
    public ResponseEntity<String> cancelAppointment(@RequestHeader("Authorization") String authHeader,
                                                    @PathVariable Long id) {
        String email = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        String message = patientService.cancelAppointment(email, id);
        return ResponseEntity.ok(message);
    }

    // ✅ 7. List all doctors
    @GetMapping("/doctors")
    public ResponseEntity<List<DoctorResponse>> listDoctors() {
        return ResponseEntity.ok(patientService.listAllDoctors());
    }

    // ✅ 8. View prescriptions
    @GetMapping("/prescriptions")
    public ResponseEntity<List<Prescription>> getMyPrescriptions(@RequestHeader("Authorization") String authHeader) {
        String email = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(patientService.getPrescriptions(email));
    }
}
