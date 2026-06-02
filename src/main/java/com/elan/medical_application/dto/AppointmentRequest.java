package com.elan.medical_application.dto;

import java.time.LocalDateTime;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentRequest {
	private Long patientId;
	private Long doctorId;
	private LocalDateTime  appointmentDatetime; // ISO 8601 format (yyyy-MM-dd'T'HH:mm)
	private String reason;
}	
