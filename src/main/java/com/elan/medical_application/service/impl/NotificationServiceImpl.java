package com.elan.medical_application.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.elan.medical_application.dto.NotificationResponse;
import com.elan.medical_application.enums.NotificationStatus;
import com.elan.medical_application.enums.NotificationType;
import com.elan.medical_application.model.Notification;
import com.elan.medical_application.model.User;
import com.elan.medical_application.repository.NotificationRepository;
import com.elan.medical_application.repository.UserRepository;
import com.elan.medical_application.service.NotificationService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Override
    public List<NotificationResponse> getUserNotifications(Long userId) {
        return notificationRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public String markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        notification.setIsRead(true);
        notificationRepository.save(notification);
        return "Notification marked as read.";
    }

    @Override
    public String createNotification(Long userId, String subject, String content, String type) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Notification notification = Notification.builder()
                .user(user)
                .subject(subject)
                .content(content)
                .type(NotificationType.valueOf(type))
                .status(NotificationStatus.SENT)
                .isRead(false)
                .sentAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);
        return "Notification created successfully!";
    }

    private NotificationResponse mapToResponse(Notification notification) {
        return NotificationResponse.builder()
                .id(notification.getId())
                .subject(notification.getSubject())
                .content(notification.getContent())
                .type(notification.getType())
                .status(notification.getStatus())
                .sentAt(notification.getSentAt())
                .isRead(notification.getIsRead())
                .build();
    }
}
