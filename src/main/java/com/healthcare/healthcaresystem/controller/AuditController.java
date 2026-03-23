package com.healthcare.healthcaresystem.controller;

import com.healthcare.healthcaresystem.model.AuditLog;
import com.healthcare.healthcaresystem.repository.AuditLogRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
public class AuditController {

    private final AuditLogRepository repo;

    public AuditController(AuditLogRepository repo) {
        this.repo = repo;
    }

    // 🔥 GET ALL LOGS
    @GetMapping
    public List<AuditLog> getAllLogs() {
        return repo.findAll();
    }

    // 🔥 FILTER BY TYPE
    @GetMapping("/search")
    public List<AuditLog> getLogsByType(@RequestParam String type) {
        return repo.findByAction(type);
    }
}