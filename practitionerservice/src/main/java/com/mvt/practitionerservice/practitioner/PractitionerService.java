package com.mvt.practitionerservice.practitioner;

import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;

@Service
public class PractitionerService {
    private final PractitionerRepository repo;

    public PractitionerService(PractitionerRepository repo) {
        this.repo = repo;
    }

    public List<Practitioner> all() {
        return repo.findAll();
    }

    public Practitioner byId(Long id) {
        return one(id);
    }

    public List<Practitioner> bySpecialty(String specialty) {
        return repo.findBySpecialtyIgnoreCase(specialty);
    }

    public Practitioner one(Long id) {
        return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Practitioner not found"));
    }

    public Practitioner save(Practitioner practitioner) {
        return repo.save(practitioner);
    }

    public void delete(Long id) {
        one(id);
        repo.deleteById(id);
    }
}