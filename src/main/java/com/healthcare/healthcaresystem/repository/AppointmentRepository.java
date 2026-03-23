package com.healthcare.healthcaresystem.repository;

import com.healthcare.healthcaresystem.model.Appointment;
import com.healthcare.healthcaresystem.model.Doctor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // 🔹 Find appointment by doctor + time slot
    Optional<Appointment> findByDoctorAndTimeSlot(Doctor doctor, String timeSlot);

    // 🔥 Count appointments for a doctor (used for smart allocation)
    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.doctor.id = :doctorId")
    long countByDoctorId(@Param("doctorId") Long doctorId);
}