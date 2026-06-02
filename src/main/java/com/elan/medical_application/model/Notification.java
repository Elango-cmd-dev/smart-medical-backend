package com.elan.medical_application.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.elan.medical_application.enums.NotificationStatus;
import com.elan.medical_application.enums.NotificationType;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "notifications")
public class Notification {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;

	private String subject;

	@Enumerated(EnumType.STRING)
	private NotificationStatus status;

	@Enumerated(EnumType.STRING)
	private NotificationType type;

	@Column(columnDefinition = "TEXT")
	private String content;

	private LocalDateTime sentAt;
	private Boolean isRead;
}
