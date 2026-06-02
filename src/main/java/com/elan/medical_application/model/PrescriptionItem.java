package com.elan.medical_application.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "prescription_items")
public class PrescriptionItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "prescription_id")
	private Prescription prescription;

	private String medicineName;
	private String dosage;
	private String frequency;
	private String duration;
	private String instructions;
}
