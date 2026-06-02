package com.elan.medical_application.dto;

import com.elan.medical_application.enums.RoleType;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
	private String fullName;
	private String email;
	private String password;
	private String phone;
	private RoleType role; // ADMIN, DOCTOR, PATIENT
}
