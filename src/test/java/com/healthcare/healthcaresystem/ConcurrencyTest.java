package com.healthcare.healthcaresystem;

import com.healthcare.healthcaresystem.model.Appointment;
import com.healthcare.healthcaresystem.model.Doctor;
import com.healthcare.healthcaresystem.model.Patient;
import com.healthcare.healthcaresystem.repository.DoctorRepository;
import com.healthcare.healthcaresystem.repository.PatientRepository;
import com.healthcare.healthcaresystem.service.AppointmentService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.*;

@SpringBootTest
public class ConcurrencyTest {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private PatientRepository patientRepo;

    @Test
    void simulateConcurrentBookings() throws InterruptedException {

        int users = 100; // 🔥 change to 500 or 1000 later

        ExecutorService executor = Executors.newFixedThreadPool(20);

        CountDownLatch latch = new CountDownLatch(users);

        Doctor doctor = doctorRepo.findAll().get(0);
        Patient patient = patientRepo.findAll().get(0);

        int success = 0;
        int failed = 0;

        for (int i = 0; i < users; i++) {

            executor.submit(() -> {
                try {
                    Appointment appointment = new Appointment();
                    appointment.setDoctor(doctor);
                    appointment.setPatient(patient);
                    appointment.setTimeSlot("10AM");
                    appointment.setEmergency(false);

                    appointmentService.bookAppointment(appointment);

                    System.out.println("✅ BOOKED");

                } catch (Exception e) {
                    System.out.println("❌ FAILED: " + e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        System.out.println("🔥 TEST COMPLETED");
    }
}