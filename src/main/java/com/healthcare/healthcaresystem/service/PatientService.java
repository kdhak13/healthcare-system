package com.healthcare.healthcaresystem.service;

import com.healthcare.healthcaresystem.model.Patient;
import com.healthcare.healthcaresystem.model.PatientHistory;
import com.healthcare.healthcaresystem.repository.PatientRepository;
import com.healthcare.healthcaresystem.repository.PatientHistoryRepository;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientHistoryRepository historyRepo;

    // ✅ CREATE PATIENT
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // ✅ GET ALL PATIENTS
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // ✅ GET PATIENT BY ID
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    // ✅ UPDATE PATIENT (WITH VERSION HISTORY)
    public Patient updatePatient(Patient patient) {

        Patient existing = patientRepository.findById(patient.getId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        // 🔥 SAVE OLD VERSION INTO HISTORY
        PatientHistory history = new PatientHistory();
        history.setPatientId(existing.getId());
        history.setName(existing.getName());
        history.setAge(existing.getAge());
        history.setVersion(existing.getVersion());
        history.setTimestamp(LocalDateTime.now());

        historyRepo.save(history);

        // ✅ UPDATE NEW DATA
        existing.setName(patient.getName());
        existing.setAge(patient.getAge());

        return patientRepository.save(existing);
    }

    // ✅ DELETE PATIENT
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}