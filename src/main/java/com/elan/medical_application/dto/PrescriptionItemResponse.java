package com.elan.medical_application.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionItemResponse {
	private String medicineName;
	private String dosage;
	private String frequency;
	private String duration;
	private String instructions;
}
