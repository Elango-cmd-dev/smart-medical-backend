package com.elan.medical_application.service;

import java.util.List;
import com.elan.medical_application.dto.AuditLogResponse;
import com.elan.medical_application.dto.NotificationResponse;
import com.elan.medical_application.dto.UserAdminResponse;

public interface AdminService {
    List<UserAdminResponse> listAllUsers();
    String updateUserStatus(Long userId, Boolean isActive);
    List<AuditLogResponse> listAuditLogs();
    List<NotificationResponse> listAllNotifications();
    String deleteUser(Long id);

}

