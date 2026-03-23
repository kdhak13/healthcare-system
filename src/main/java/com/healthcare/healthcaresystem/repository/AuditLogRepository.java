package com.healthcare.healthcaresystem.repository;

import com.healthcare.healthcaresystem.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByAction(String action);

}
