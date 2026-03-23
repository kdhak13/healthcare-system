package com.healthcare.healthcaresystem.controller;

import com.healthcare.healthcaresystem.model.Doctor;
import com.healthcare.healthcaresystem.repository.DoctorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorRepository repo;

    public DoctorController(DoctorRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return repo.save(doctor);
    }

    @GetMapping
    public List<Doctor> getAll() {
        return repo.findAll();
    }
}