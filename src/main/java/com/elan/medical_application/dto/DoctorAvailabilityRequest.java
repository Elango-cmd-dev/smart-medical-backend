package com.elan.medical_application.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorAvailabilityRequest {
	private Long doctorId;
	private String dayOfWeek; // e.g., MON, TUE, etc.
	private String startTime; // HH:mm format
	private String endTime; // HH:mm format
}
