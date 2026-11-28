package com.mvt.practitionerservice.practitioner;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/practitioners")
public class PractitionerController {
    private final PractitionerService service;

    public PractitionerController(PractitionerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Practitioner> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Practitioner one(@PathVariable Long id) {
        return service.one(id);
    }

    @GetMapping("/specialization/{specialization}")
    public List<Practitioner> bySpecialization(@PathVariable String specialization) {
        return service.bySpecialty(specialization);
    }

    @GetMapping("/available")
    public List<Practitioner> available() {
        return service.all();
    }

    @PostMapping
    public ResponseEntity<Practitioner> create(@RequestBody Practitioner practitioner) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(practitioner));
    }

    @PutMapping("/{id}")
    public Practitioner update(@PathVariable Long id, @RequestBody Practitioner practitioner) {
        practitioner.setId(id);
        return service.save(practitioner);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}