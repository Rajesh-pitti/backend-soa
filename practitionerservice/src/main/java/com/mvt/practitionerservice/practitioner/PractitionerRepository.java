package com.mvt.practitionerservice.practitioner;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PractitionerRepository extends JpaRepository<Practitioner, Long> {
    List<Practitioner> findBySpecialtyIgnoreCase(String specialty);
}