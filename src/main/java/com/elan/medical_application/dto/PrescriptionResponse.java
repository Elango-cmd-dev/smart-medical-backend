package com.elan.medical_application.dto;

import java.time.LocalDateTime;
import java.util.List;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionResponse {
	private Long id;
	private Long appointmentId;
	private Long doctorId;
	private String doctorName;
	private Long patientId;
	private String patientName;
	private String notes;
	private LocalDateTime createdAt;
	private List<PrescriptionItemResponse> items;
}
