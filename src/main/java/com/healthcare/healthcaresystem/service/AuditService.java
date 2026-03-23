package com.healthcare.healthcaresystem.service;

import com.healthcare.healthcaresystem.model.AuditLog;
import com.healthcare.healthcaresystem.repository.AuditLogRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    private final AuditLogRepository repo;

    public AuditService(AuditLogRepository repo) {
        this.repo = repo;
    }

    public void log(String action, String details) {

        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setDetails(details);
        log.setTimestamp(LocalDateTime.now());

        repo.save(log);
    }
    
}