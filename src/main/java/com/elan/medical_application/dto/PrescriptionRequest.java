package com.elan.medical_application.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionRequest {
	private Long appointmentId;
	private Long doctorId;
	private Long patientId;
	private String notes;
	private List<PrescriptionItemRequest> items;
}
