package com.mvt.appointmentservice.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.mvt.appointmentservice.model.Appointment;
import com.mvt.appointmentservice.repo.AppointmentRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentRepository repo;

    AppointmentController(AppointmentRepository repo) {
        this.repo = repo;
    } 

    @GetMapping
    List<Appointment> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    Appointment one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @GetMapping("/patient/{patientId}")
    List<Appointment> byPatient(@PathVariable Long patientId) {
        return repo.findByPatientId(patientId);
    }

    @GetMapping("/practitioner/{practitionerId}")
    List<Appointment> byPractitioner(@PathVariable Long practitionerId) {
        return repo.findByPractitionerId(practitionerId);
    }

    @PostMapping
    ResponseEntity<?> create(@Valid @RequestBody Appointment appointment) {
        if (!repo.findByPractitionerIdAndAppointmentTimeAndStatusNot(
                appointment.getPractitionerId(), appointment.getAppointmentTime(), "CANCELLED").isEmpty()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "appointment conflict"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(appointment));
    }

    @PutMapping("/{id}/confirm")
    Appointment confirm(@PathVariable Long id) {
        return changeStatus(id, "CONFIRMED");
    }

    @PutMapping("/{id}/cancel")
    Appointment cancel(@PathVariable Long id) {
        return changeStatus(id, "CANCELLED");
    }

    @PutMapping("/{id}/start-consultation")
    Appointment startConsultation(@PathVariable Long id) {
        Appointment appointment = one(id);
        appointment.setConsultationStatus("IN_PROGRESS");
        return repo.save(appointment);
    }

    @PutMapping("/{id}/complete-consultation")
    Appointment completeConsultation(@PathVariable Long id) {
        Appointment appointment = one(id);
        appointment.setConsultationStatus("COMPLETED");
        return repo.save(appointment);
    }

    @PatchMapping("/{id}/status")
    Appointment status(@PathVariable Long id, @RequestParam String value) {
        if (!Set.of("PENDING", "CONFIRMED", "CANCELLED", "COMPLETED").contains(value)) {
            throw new IllegalArgumentException("invalid appointment status");
        }
        return changeStatus(id, value);
    }

    @PatchMapping("/{id}/consultation-status")
    Appointment consultationStatus(@PathVariable Long id, @RequestParam String value) {
        if (!Set.of("NOT_STARTED", "IN_PROGRESS", "COMPLETED").contains(value)) {
            throw new IllegalArgumentException("invalid consultation status");
        }
        Appointment appointment = one(id);
        appointment.setConsultationStatus(value);
        return repo.save(appointment);
    }

    @PutMapping("/{id}")
    Appointment update(@PathVariable Long id, @Valid @RequestBody Appointment appointment) {
        one(id);
        appointment.setId(id);
        return repo.save(appointment);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        one(id);
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private Appointment changeStatus(Long id, String status) {
        Appointment appointment = one(id);
        appointment.setStatus(status);
        return repo.save(appointment);
    }
}