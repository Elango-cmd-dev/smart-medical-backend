package com.elan.medical_application.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import com.elan.medical_application.enums.Gender;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "patients")
public class Patient {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	private LocalDate dob;

	@Enumerated(EnumType.STRING)
	private Gender gender;

	private String address;
	@Column(columnDefinition = "TEXT")
	private String medicalHistorySummary;
}
