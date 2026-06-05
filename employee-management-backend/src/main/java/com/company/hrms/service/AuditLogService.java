package com.company.hrms.service;

import com.company.hrms.entity.AuditLog;
import com.company.hrms.repository.AuditLogRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public void log(
            String action,
            String performedBy,
            String details) {

        AuditLog auditLog = AuditLog.builder()
                .action(action)
                .performedBy(performedBy)
                .details(details)
                .build();

        auditLogRepository.save(auditLog);
    }
}