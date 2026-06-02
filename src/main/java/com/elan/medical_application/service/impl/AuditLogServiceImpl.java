package com.elan.medical_application.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.elan.medical_application.dto.AuditLogResponse;
import com.elan.medical_application.model.AuditLog;
import com.elan.medical_application.model.User;
import com.elan.medical_application.repository.AuditLogRepository;
import com.elan.medical_application.repository.UserRepository;
import com.elan.medical_application.service.AuditService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditService {

	private final AuditLogRepository auditLogRepository;
	private final UserRepository userRepository;

	@Override
	public void recordAction(Long userId, String action, String entityName, Long entityId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		AuditLog log = AuditLog.builder().user(user).action(action).entityName(entityName).entityId(entityId)
				.timestamp(LocalDateTime.now()).build();

		auditLogRepository.save(log);
	}

	@Override
	public List<AuditLogResponse> listAllLogs() {
		return auditLogRepository.findAll().stream()
				.map(log -> AuditLogResponse.builder().id(log.getId()).userName(log.getUser().getFullName())
						.action(log.getAction()).entityName(log.getEntityName()).entityId(log.getEntityId())
						.timestamp(log.getTimestamp().toString()).build())
				.collect(Collectors.toList());
	}
}
