package com.healthcare.healthcaresystem.service;

import com.healthcare.healthcaresystem.model.Appointment;
import com.healthcare.healthcaresystem.model.Doctor;
import com.healthcare.healthcaresystem.repository.AppointmentRepository;
import com.healthcare.healthcaresystem.repository.DoctorRepository;

import org.springframework.retry.annotation.Retryable;
import org.springframework.retry.annotation.Backoff;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final DoctorRepository doctorRepo;
    private final AuditService auditService;
    private final AppointmentRepository repository;
    private final DoctorAllocationService allocationService;

    public AppointmentService(AppointmentRepository repository,
                              DoctorAllocationService allocationService,
                              DoctorRepository doctorRepo,
                              AuditService auditService) {
        this.repository = repository;
        this.allocationService = allocationService;
        this.doctorRepo = doctorRepo;
        this.auditService = auditService;
    }

    // ✅ RETRY + TRANSACTION AT METHOD LEVEL
    @Retryable(
        value = { OptimisticLockingFailureException.class, RuntimeException.class },
        maxAttempts = 3,
        backoff = @Backoff(delay = 100)
    )
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Appointment bookAppointment(Appointment appointment) {

        Doctor doctor = allocationService.assignDoctor(appointment.isEmergency());

        appointment.setDoctor(doctor);

        repository.findByDoctorAndTimeSlot(
                doctor,
                appointment.getTimeSlot()
        ).ifPresent(a -> {
            throw new RuntimeException("Slot already booked!");
        });

        Appointment saved = repository.save(appointment);

        auditService.log(
                "BOOK_SUCCESS",
                "Doctor: " + doctor.getName() +
                        ", Slot: " + appointment.getTimeSlot()
        );

        return saved;
    }

    // ✅ GET ALL
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    // ✅ DELETE
    public void deleteAppointment(Long id) {
        repository.deleteById(id);
    }
}