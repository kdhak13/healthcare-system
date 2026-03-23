package com.healthcare.healthcaresystem.controller;

import com.healthcare.healthcaresystem.model.Patient;
import com.healthcare.healthcaresystem.repository.PatientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientRepository repo;

    public PatientController(PatientRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return repo.save(patient);
    }

    @GetMapping
    public List<Patient> getAll() {
        return repo.findAll();
    }
}