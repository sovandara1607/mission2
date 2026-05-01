package com.hospital.mission2.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "appointments")
public class Appointment {
    @Id
    private String appointment_id;

    private String patient_id;
    private String doctor_id;
    private LocalDate appointment_date;
    private String status;

    public Appointment() {
    }

    public Appointment(String appointment_id, String patient_id, String doctor_id, LocalDate appointment_date,
            String status) {
        this.appointment_id = appointment_id;
        this.patient_id = patient_id;
        this.doctor_id = doctor_id;
        this.appointment_date = appointment_date;
        this.status = status;
    }

    public String getAppointment_id() {
        return appointment_id;
    }

    public void setAppointment_id(String appointment_id) {
        this.appointment_id = appointment_id;
    }

    public String getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(String patient_id) {
        this.patient_id = patient_id;
    }

    public String getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(String doctor_id) {
        this.doctor_id = doctor_id;
    }

    public LocalDate getAppointment_date() {
        return appointment_date;
    }

    public void setAppointment_date(LocalDate appointment_date) {
        this.appointment_date = appointment_date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointment_id='" + appointment_id + '\'' +
                ", patient_id='" + patient_id + '\'' +
                ", doctor_id='" + doctor_id + '\'' +
                ", appointment_date=" + appointment_date +
                ", status='" + status + '\'' +
                '}';
    }
}
