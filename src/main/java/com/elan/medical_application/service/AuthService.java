package com.elan.medical_application.service;

import com.elan.medical_application.dto.ChangePasswordRequest;
import com.elan.medical_application.dto.EmailRequest;
import com.elan.medical_application.dto.LoginRequest;
import com.elan.medical_application.dto.OtpVerificationRequest;
import com.elan.medical_application.dto.RegisterRequest;
import com.elan.medical_application.dto.ResetPasswordRequest;
import com.elan.medical_application.dto.UserResponse;

public interface AuthService {

    String registerUser(RegisterRequest request);
    UserResponse loginUser(LoginRequest request);
    String verifyEmail(OtpVerificationRequest request);
    String resendOtp(EmailRequest request);
    String forgotPassword(EmailRequest request);
    String verifyResetOtp(OtpVerificationRequest request);
    String resetPassword(ResetPasswordRequest request);
    String changePassword(ChangePasswordRequest request);
    boolean validateToken(String token);

}
