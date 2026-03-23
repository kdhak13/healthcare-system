package com.healthcare.healthcaresystem.repository;

import com.healthcare.healthcaresystem.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}