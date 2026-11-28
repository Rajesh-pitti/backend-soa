package com.mvt.appointmentservice.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mvt.appointmentservice.model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByPractitionerIdAndAppointmentTimeAndStatusNot(Long practitionerId, String appointmentTime, String status);
    List<Appointment> findByPatientId(Long patientId);
    List<Appointment> findByPractitionerId(Long practitionerId);
}