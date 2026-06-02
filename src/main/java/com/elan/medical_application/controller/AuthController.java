package com.elan.medical_application.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.elan.medical_application.dto.ChangePasswordRequest;
import com.elan.medical_application.dto.EmailRequest;
import com.elan.medical_application.dto.LoginRequest;
import com.elan.medical_application.dto.OtpVerificationRequest;
import com.elan.medical_application.dto.RegisterRequest;
import com.elan.medical_application.dto.ResetPasswordRequest;
import com.elan.medical_application.dto.UserResponse;
import com.elan.medical_application.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Allow Angular frontend
public class AuthController {

    private final AuthService authService;

    // ✅ 1. Register new user
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.registerUser(request));
    }

    // ✅ 2. Login user (returns token + user info)
    @PostMapping("/login")
    public ResponseEntity<UserResponse> loginUser(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.loginUser(request));
    }

    // ✅ 3. Verify email using OTP
    @PostMapping("/verify-email")
    public ResponseEntity<String> verifyEmail(@RequestBody OtpVerificationRequest request) {
        return ResponseEntity.ok(authService.verifyEmail(request));
    }

    // ✅ 4. Resend OTP
    @PostMapping("/resend-otp")
    public ResponseEntity<String> resendOtp(@RequestBody EmailRequest request) {
        return ResponseEntity.ok(authService.resendOtp(request));
    }

    // ✅ 5. Forgot password — send reset OTP/email
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody EmailRequest request) {
        return ResponseEntity.ok(authService.forgotPassword(request));
    }

    // ✅ 6. Verify password reset OTP
    @PostMapping("/verify-reset-otp")
    public ResponseEntity<String> verifyResetOtp(@RequestBody OtpVerificationRequest request) {
        return ResponseEntity.ok(authService.verifyResetOtp(request));
    }

    // ✅ 7. Reset password
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequest request) {
        return ResponseEntity.ok(authService.resetPassword(request));
    }

    // ✅ 8. Change password (for logged-in users)
    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestBody ChangePasswordRequest request) {
        return ResponseEntity.ok(authService.changePassword(request));
    }

    // ✅ 9. Validate Token (for frontend auto-login)
    @GetMapping("/validate-token")
    public ResponseEntity<Boolean> validateToken(@RequestParam String token) {
        return ResponseEntity.ok(authService.validateToken(token));
    }
}
