package com.elan.medical_application.service;

import java.util.List;
import com.elan.medical_application.dto.NotificationResponse;

public interface NotificationService {
    List<NotificationResponse> getUserNotifications(Long userId);
    String markAsRead(Long notificationId);
    String createNotification(Long userId, String subject, String content, String type);
}
