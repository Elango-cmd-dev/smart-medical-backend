package com.elan.medical_application.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.elan.medical_application.enums.AppointmentStatus;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "appointments")
public class Appointment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "patient_id")
	private Patient patient;

	@ManyToOne
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;

	private LocalDateTime appointmentDatetime;

	@Enumerated(EnumType.STRING)
	private AppointmentStatus status;

	@Column(columnDefinition = "TEXT")
	private String reason;

	private LocalDateTime createdAt;
}
