package com.aurora.bank.audit;

import org.springframework.stereotype.Service;

@Service
public class AuditService {

    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    public void log(Long userId, String action, String resourceType, String resourceId, String description) {
        AuditEvent event = new AuditEvent(userId, action, resourceType, resourceId, description);
        auditRepository.save(event);
    }
}
