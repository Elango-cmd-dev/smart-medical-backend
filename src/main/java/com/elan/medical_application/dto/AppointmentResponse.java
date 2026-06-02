package com.elan.medical_application.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentResponse {
	private Long id;
	private Long patientId;
	private String patientName;
	private Long doctorId;
	private String doctorName;
	private LocalDateTime appointmentDatetime;
	private String status;
	private String reason;
}
