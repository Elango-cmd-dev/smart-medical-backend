package com.elan.medical_application.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailRequest {
	private Long userId;
	private String email;
	private String subject;
	private String content;
}
