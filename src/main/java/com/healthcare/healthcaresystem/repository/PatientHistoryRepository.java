package com.healthcare.healthcaresystem.repository;

import com.healthcare.healthcaresystem.model.PatientHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientHistoryRepository extends JpaRepository<PatientHistory, Long> {
}