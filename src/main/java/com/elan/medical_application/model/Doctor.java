package com.elan.medical_application.model;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "doctors")
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	private String specialization;
	private String qualifications;
	private int experienceYears;
	private String clinicAddress;
	
	@Column(name = "consultation_fee", precision = 10, scale = 2)
	private BigDecimal consultationFee;
}
