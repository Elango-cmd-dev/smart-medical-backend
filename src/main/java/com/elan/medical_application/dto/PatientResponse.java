package com.elan.medical_application.dto;

import java.time.LocalDate;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientResponse {
	private Long id;
	private String fullName;
	private LocalDate dob;
	private String gender;
	private String address;
	private String medicalHistorySummary;
	private String email;
	private String phone;
}
