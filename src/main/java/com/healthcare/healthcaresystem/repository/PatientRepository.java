package com.healthcare.healthcaresystem.repository;

import com.healthcare.healthcaresystem.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}