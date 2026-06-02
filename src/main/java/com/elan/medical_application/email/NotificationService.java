package com.elan.medical_application.email;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import com.elan.medical_application.dto.NotificationResponse;
import com.elan.medical_application.enums.NotificationStatus;
import com.elan.medical_application.enums.NotificationType;
import com.elan.medical_application.model.Notification;
import com.elan.medical_application.model.User;
import com.elan.medical_application.repository.NotificationRepository;
import com.elan.medical_application.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    // ✅ Send notification (in-app or email)
    public void sendNotification(Long userId, String subject, String content, boolean sendEmail) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Notification notification = Notification.builder()
                .user(user)
                .subject(subject)
                .content(content)
                .status(NotificationStatus.PENDING)
                .type(sendEmail ? NotificationType.EMAIL : NotificationType.IN_APP)
                .isRead(false)
                .sentAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        if (sendEmail) {
            emailService.sendEmail(user.getEmail(), subject, content);
            notification.setStatus(NotificationStatus.SENT);
            notificationRepository.save(notification);
        }
    }

    // ✅ Get all notifications for a specific user
    public List<NotificationResponse> getNotificationsForUser(Long userId) {
        return notificationRepository.findByUserId(userId).stream()
                .map(n -> NotificationResponse.builder()
                        .id(n.getId())
                        .subject(n.getSubject())
                        .content(n.getContent())
                        .status(n.getStatus())
                        .type(n.getType())
                        .isRead(n.getIsRead())
                        .sentAt(n.getSentAt())
                        .build())
                .toList();
    }

    // ✅ Mark notification as read
    public void markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        notification.setIsRead(true);
        notificationRepository.save(notification);
    }
}


