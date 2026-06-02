package com.elan.medical_application.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.elan.medical_application.dto.PrescriptionRequest;
import com.elan.medical_application.dto.PrescriptionResponse;
import com.elan.medical_application.security.JwtTokenProvider;
import com.elan.medical_application.service.PrescriptionService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;
    private final JwtTokenProvider jwtTokenProvider;

    // ✅ 1. Doctor creates prescription for a patient
    @PostMapping("/create")
    public ResponseEntity<PrescriptionResponse> createPrescription(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody PrescriptionRequest request) {

        String doctorEmail = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(prescriptionService.createPrescription(doctorEmail, request));
    }

    // ✅ 2. Doctor views all prescriptions they’ve issued
    @GetMapping("/doctor")
    public ResponseEntity<List<PrescriptionResponse>> getDoctorPrescriptions(
            @RequestHeader("Authorization") String authHeader) {

        String doctorEmail = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(prescriptionService.getDoctorPrescriptions(doctorEmail));
    }

    // ✅ 3. Patient views all their prescriptions
    @GetMapping("/patient")
    public ResponseEntity<List<PrescriptionResponse>> getPatientPrescriptions(
            @RequestHeader("Authorization") String authHeader) {

        String patientEmail = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(prescriptionService.getPatientPrescriptions(patientEmail));
    }

    // ✅ 4. View single prescription details (both doctor & patient can view)
    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionResponse> getPrescriptionById(
            @RequestHeader("Authorization") String authHeader,
            @PathVariable Long id) {

        String email = jwtTokenProvider.getUsernameFromJwt(authHeader.substring(7));
        return ResponseEntity.ok(prescriptionService.getPrescriptionById(email, id));
    }

    // ✅ 5. Admin can list all prescriptions in the system
    @GetMapping("/all")
    public ResponseEntity<List<PrescriptionResponse>> getAllPrescriptions() {
        return ResponseEntity.ok(prescriptionService.getAllPrescriptions());
    }

    // ✅ 6. Delete a prescription (Admin only)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePrescription(@PathVariable Long id) {
        return ResponseEntity.ok(prescriptionService.deletePrescription(id));
    }
}

