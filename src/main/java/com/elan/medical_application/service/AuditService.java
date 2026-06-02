package com.elan.medical_application.service;

import java.util.List;
import com.elan.medical_application.dto.AuditLogResponse;

public interface AuditService {
	void recordAction(Long userId, String action, String entityName, Long entityId);

    List<AuditLogResponse> listAllLogs();
}
