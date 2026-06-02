package com.elan.medical_application.dto;

import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorResponse {
	private Long id;
	private String fullName;
	private String specialization;
	private String qualifications;
	private int experienceYears;
	private String clinicAddress;
	private BigDecimal consultationFee;
	private String email;
	private String phone;
}
