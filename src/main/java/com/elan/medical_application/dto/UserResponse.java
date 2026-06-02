package com.elan.medical_application.dto;

import com.elan.medical_application.enums.RoleType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
	private Long id;
	private String fullName;
	private String email;
	private String phone;
	private RoleType role;
	private Boolean isActive;
	private Boolean emailVerified;
	private String token;
	private String address;

}