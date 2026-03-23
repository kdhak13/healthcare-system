package com.healthcare.healthcaresystem.controller;

import com.healthcare.healthcaresystem.model.Appointment;
import com.healthcare.healthcaresystem.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    // ✅ CREATE
    @PostMapping
    public Appointment book(@RequestBody Appointment appointment) {
        return service.bookAppointment(appointment);
    }

    // ✅ GET ALL
    @GetMapping
    public List<Appointment> getAll() {
        return service.getAllAppointments();
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteAppointment(id);
        return "Deleted successfully";
    }
}