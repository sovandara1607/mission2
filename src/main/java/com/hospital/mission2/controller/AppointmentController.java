package com.hospital.mission2.controller;

import com.hospital.mission2.entity.Appointment;
import com.hospital.mission2.entity.Doctor;
import com.hospital.mission2.entity.Patient;
import com.hospital.mission2.service.AppointmentService;
import com.hospital.mission2.service.DoctorService;
import com.hospital.mission2.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;


    @GetMapping("")
    public String listAppointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("patientNames", buildPatientNameMap());
        model.addAttribute("doctorNames", buildDoctorNameMap());
        return "appointments";
    }

    @PostMapping("")
    public String createAppointment(@ModelAttribute Appointment appointment, RedirectAttributes ra) {
        appointmentService.createAppointment(appointment);
        ra.addFlashAttribute("success", "Appointment created successfully!");
        return "redirect:/appointments";
    }

    @GetMapping("/{id}/edit")
    public String editAppointment(@PathVariable String id, Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        model.addAttribute("appointment", appointmentService.getAppointmentById(id).orElse(new Appointment()));
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("patientNames", buildPatientNameMap());
        model.addAttribute("doctorNames", buildDoctorNameMap());
        model.addAttribute("editMode", true);
        model.addAttribute("editId", id);
        return "appointments";
    }

    @PostMapping("/{id}")
    public String updateAppointment(@PathVariable String id, @ModelAttribute Appointment appointment, RedirectAttributes ra) {
        appointmentService.updateAppointment(id, appointment);
        ra.addFlashAttribute("success", "Appointment updated successfully!");
        return "redirect:/appointments";
    }

    @GetMapping("/{id}/delete")
    public String deleteAppointment(@PathVariable String id, RedirectAttributes ra) {
        appointmentService.deleteAppointment(id);
        ra.addFlashAttribute("success", "Appointment deleted successfully!");
        return "redirect:/appointments";
    }

    private Map<String, String> buildPatientNameMap() {
        return patientService.getAllPatients().stream()
                .collect(Collectors.toMap(
                        Patient::getPatient_id,
                        p -> p.getFirst_name() + " " + p.getLast_name()
                ));
    }

    private Map<String, String> buildDoctorNameMap() {
        return doctorService.getAllDoctors().stream()
                .collect(Collectors.toMap(
                        Doctor::getDoctor_id,
                        d -> "Dr. " + d.getFirst_name() + " " + d.getLast_name()
                ));
    }
}