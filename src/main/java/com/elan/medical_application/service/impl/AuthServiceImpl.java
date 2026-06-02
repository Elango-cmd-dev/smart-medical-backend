package com.elan.medical_application.service.impl;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.elan.medical_application.dto.*;
import com.elan.medical_application.enums.RoleType;
import com.elan.medical_application.model.User;
import com.elan.medical_application.repository.UserRepository;
import com.elan.medical_application.security.JwtTokenProvider;
import com.elan.medical_application.security.UserDetailsImpl;
import com.elan.medical_application.service.AuthService;
import com.elan.medical_application.service.EmailService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

	private final EmailService emailService;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtTokenProvider jwtTokenProvider;

	// ✅ 1. Register new user
	@Override
	public String registerUser(RegisterRequest request) {
		if (userRepository.existsByEmail(request.getEmail())) {
			return "Email already registered!";
		}

		User user = new User();
		user.setFullName(request.getFullName());
		user.setEmail(request.getEmail());
		user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
		user.setRole(request.getRole());
		user.setIsActive(true);
		user.setEmailVerified(false);
		user.setOtpCode(generateOtp());
		user.setOtpExpiry(LocalDateTime.now().plusMinutes(10));

		userRepository.save(user);
		emailService.sendOtpEmail(user.getEmail(), user.getOtpCode());

		// TODO: Send welcome + OTP email
		return "Registration successful! Please verify your email.";
	}

	// ✅ 2. Login user
	@Override
	public UserResponse loginUser(LoginRequest request) {
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

		String token = jwtTokenProvider.generateToken(authentication);
		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

		return UserResponse.builder().id(userDetails.getId()).fullName(userDetails.getFullName())
				.email(userDetails.getEmail()).role(RoleType.valueOf(userDetails.getAuthorities().stream()
						.map(GrantedAuthority::getAuthority).findFirst().orElse("PATIENT")))
				.isActive(true).emailVerified(true).token(token).build();
	}

	// ✅ 3. Verify Email OTP
	@Override
	public String verifyEmail(OtpVerificationRequest request) {
		Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
		if (userOpt.isEmpty())
			return "User not found.";

		User user = userOpt.get();
		if (user.getOtpCode().equals(request.getOtpCode()) && user.getOtpExpiry().isAfter(LocalDateTime.now())) {
			user.setEmailVerified(true);
			user.setOtpCode(null);
			userRepository.save(user);
			return "Email verified successfully!";
		}
		return "Invalid or expired OTP.";
	}

	// ✅ 4. Resend OTP
	@Override
	public String resendOtp(EmailRequest request) {
		Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
		if (userOpt.isEmpty())
			return "User not found.";

		User user = userOpt.get();
		user.setOtpCode(generateOtp());
		user.setOtpExpiry(LocalDateTime.now().plusMinutes(10));
		userRepository.save(user);
		// TODO: send OTP email again
		return "OTP resent successfully!";
	}

	// ✅ 5. Forgot Password → Send OTP
	@Override
	public String forgotPassword(EmailRequest request) {
		Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
		if (userOpt.isEmpty())
			return "Email not registered.";

		User user = userOpt.get();
		user.setOtpCode(generateOtp());
		user.setOtpExpiry(LocalDateTime.now().plusMinutes(10));
		userRepository.save(user);
		// TODO: send password reset OTP email
		return "Password reset OTP sent to your email.";
	}

	// ✅ 6. Verify Reset OTP
	@Override
	public String verifyResetOtp(OtpVerificationRequest request) {
		Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
		if (userOpt.isEmpty())
			return "User not found.";

		User user = userOpt.get();
		if (user.getOtpCode().equals(request.getOtpCode()) && user.getOtpExpiry().isAfter(LocalDateTime.now())) {
			return "OTP verified. You can now reset your password.";
		}
		return "Invalid or expired OTP.";
	}

	// ✅ 7. Reset Password
	@Override
	public String resetPassword(ResetPasswordRequest request) {
		Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
		if (userOpt.isEmpty())
			return "User not found.";

		User user = userOpt.get();
		if (user.getOtpCode() == null || !user.getOtpCode().equals(request.getOtpCode())
				|| user.getOtpExpiry().isBefore(LocalDateTime.now())) {
			return "Invalid or expired OTP.";
		}

		user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
		user.setOtpCode(null);
		user.setOtpExpiry(null);
		userRepository.save(user);
		return "Password reset successfully.";
	}

	// ✅ 8. Change Password (Logged-in user)
	@Override
	public String changePassword(ChangePasswordRequest request) {
		// For simplicity, assume email from SecurityContextHolder later
		// Hardcode or extend to fetch user from context
		return "Password changed successfully (mock).";
	}

	// ✅ 9. Validate Token
	@Override
	public boolean validateToken(String token) {
		return jwtTokenProvider.validateToken(token);
	}

	// 🔹 Utility → OTP generator
	private String generateOtp() {
		return String.format("%06d", new Random().nextInt(999999));
	}
}
