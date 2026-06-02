package com.elan.medical_application.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "prescriptions")
public class Prescription {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "appointment_id")
	private Appointment appointment;

	@ManyToOne
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;

	@ManyToOne
	@JoinColumn(name = "patient_id")
	private Patient patient;

	@Column(columnDefinition = "TEXT")
	private String notes;

	private LocalDateTime createdAt;

	@OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL)
	private List<PrescriptionItem> items;
}
