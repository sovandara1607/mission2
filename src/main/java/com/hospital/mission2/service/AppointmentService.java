package com.hospital.mission2.service;

import com.hospital.mission2.entity.Appointment;
import com.hospital.mission2.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Optional<Appointment> getAppointmentById(String id) {
        return appointmentRepository.findById(id);
    }

    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public Appointment updateAppointment(String id, Appointment appointmentDetails) {
        return appointmentRepository.findById(id)
                .map(appointment -> {
                    appointment.setPatient_id(appointmentDetails.getPatient_id());
                    appointment.setDoctor_id(appointmentDetails.getDoctor_id());
                    appointment.setAppointment_date(appointmentDetails.getAppointment_date());
                    appointment.setStatus(appointmentDetails.getStatus());
                    return appointmentRepository.save(appointment);
                })
                .orElseGet(() -> {
                    appointmentDetails.setAppointment_id(id);
                    return appointmentRepository.save(appointmentDetails);
                });
    }

    public void deleteAppointment(String id) {
        appointmentRepository.deleteById(id);
    }
}
