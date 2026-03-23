package com.healthcare.healthcaresystem.service;

import com.healthcare.healthcaresystem.model.Doctor;
import com.healthcare.healthcaresystem.repository.DoctorRepository;
import com.healthcare.healthcaresystem.repository.AppointmentRepository;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

@Service
public class DoctorAllocationService {

    private final DoctorRepository doctorRepo;
    private final AppointmentRepository appointmentRepo;

    public DoctorAllocationService(DoctorRepository doctorRepo,
                                   AppointmentRepository appointmentRepo) {
        this.doctorRepo = doctorRepo;
        this.appointmentRepo = appointmentRepo;
    }

    public Doctor assignDoctor(boolean isEmergency) {

        List<Doctor> doctors = doctorRepo.findAll();

        if (doctors.isEmpty()) {
            throw new RuntimeException("No doctors available");
        }

        // 🔥 EMERGENCY OVERRIDE
        if (isEmergency) {
            return doctors.stream()
                    .max(Comparator.comparingInt(Doctor::getPriority))
                    .orElse(doctors.get(0));
        }

        // 🔥 PRIORITY QUEUE (SMART ALLOCATION)
       PriorityQueue<Doctor> pq = new PriorityQueue<>(
    Comparator
        .comparingLong((Doctor d) -> appointmentRepo.countByDoctorId(d.getId()))
        .thenComparing(Doctor::getPriority)
        .reversed()
);

        pq.addAll(doctors);

        return pq.poll(); // best doctor
    }
}