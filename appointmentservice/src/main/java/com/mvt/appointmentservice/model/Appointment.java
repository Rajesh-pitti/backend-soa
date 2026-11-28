package com.mvt.appointmentservice.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
public class Appointment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id;
    @NotNull Long patientId;
    @NotNull Long practitionerId;
    @NotBlank String appointmentTime;
    String status = "PENDING";
    String consultationStatus = "NOT_STARTED";
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
    public Long getPractitionerId(){return practitionerId;} public void setPractitionerId(Long v){practitionerId=v;}
    public String getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(String v){appointmentTime=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public String getConsultationStatus(){return consultationStatus;}
    public void setConsultationStatus(String v){consultationStatus=v;}
}