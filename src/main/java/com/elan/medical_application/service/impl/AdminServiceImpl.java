package com.elan.medical_application.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.elan.medical_application.dto.AuditLogResponse;
import com.elan.medical_application.dto.NotificationResponse;
import com.elan.medical_application.dto.UserAdminResponse;
import com.elan.medical_application.model.User;
import com.elan.medical_application.repository.AuditLogRepository;
import com.elan.medical_application.repository.NotificationRepository;
import com.elan.medical_application.repository.UserRepository;
import com.elan.medical_application.service.AdminService;
import com.elan.medical_application.service.AuditService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final AuditLogRepository auditLogRepository;
    private final NotificationRepository notificationRepository;
    private final AuditService auditLogService;

    @Override
    public List<UserAdminResponse> listAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(u -> UserAdminResponse.builder()
                        .id(u.getId())
                        .fullName(u.getFullName())
                        .email(u.getEmail())
                        .phone(u.getPhone())
                        .role(u.getRole())
                        .isActive(u.getIsActive())
                        .emailVerified(u.getEmailVerified())
                        .build()
                )
                .collect(Collectors.toList());
    }

    @Override
    public String updateUserStatus(Long userId, Boolean isActive) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) return "User not found.";

        User user = userOpt.get();
        user.setIsActive(isActive);
        userRepository.save(user);

        // 🧾 Log admin action
        auditLogService.recordAction(userId, 
            isActive ? "ACTIVATE_USER" : "DEACTIVATE_USER", 
            "User", userId);

        return isActive ? "User activated successfully" : "User deactivated successfully";
    }

    @Override
    public List<AuditLogResponse> listAuditLogs() {
        return auditLogRepository.findAll().stream()
                .map(a -> AuditLogResponse.builder()
                        .id(a.getId())
                        .userName(a.getUser() != null ? a.getUser().getFullName() : "SYSTEM")
                        .action(a.getAction())
                        .entityName(a.getEntityName())
                        .entityId(a.getEntityId())
                        .timestamp(a.getTimestamp().toString())
                        .build())
                .toList();
    }

    @Override
    public List<NotificationResponse> listAllNotifications() {
        return notificationRepository.findAll().stream()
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
    
    @Override
    public String deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            return "User not found.";
        }
        userRepository.deleteById(id);
        return "User deleted successfully.";
    }

}

