package com.elan.medical_application.dto;

import java.time.LocalDateTime;

import com.elan.medical_application.enums.NotificationStatus;
import com.elan.medical_application.enums.NotificationType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponse {
    private Long id;
    private String subject;
    private String content;
    private NotificationStatus status;
    private NotificationType type;
    private Boolean isRead;
    private LocalDateTime sentAt;
}

