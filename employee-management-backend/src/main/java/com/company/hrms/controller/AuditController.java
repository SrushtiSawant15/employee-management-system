package com.company.hrms.controller;

import com.company.hrms.entity.AuditLog;
import com.company.hrms.repository.AuditLogRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditLogRepository auditLogRepository;

    @GetMapping
    public ResponseEntity<List<AuditLog>> getAuditLogs() {

        return ResponseEntity.ok(
                auditLogRepository.findAll());
    }
}