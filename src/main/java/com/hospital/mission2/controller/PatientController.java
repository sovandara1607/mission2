package com.hospital.mission2.controller;

import com.hospital.mission2.entity.Patient;
import com.hospital.mission2.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping("")
    public String listPatients(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("patient", new Patient());
        return "patients";
    }

    @PostMapping("")
    public String createPatient(@ModelAttribute Patient patient, RedirectAttributes ra) {
        patientService.createPatient(patient);
        ra.addFlashAttribute("success", "Patient created successfully!");
        return "redirect:/patients";
    }

    @GetMapping("/{id}/edit")
    public String editPatient(@PathVariable String id, Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("patient", patientService.getPatientById(id).orElse(new Patient()));
        model.addAttribute("editMode", true);
        model.addAttribute("editId", id);
        return "patients";
    }

    @PostMapping("/{id}")
    public String updatePatient(@PathVariable String id, @ModelAttribute Patient patient, RedirectAttributes ra) {
        patientService.updatePatient(id, patient);
        ra.addFlashAttribute("success", "Patient updated successfully!");
        return "redirect:/patients";
    }

    @GetMapping("/{id}/delete")
    public String deletePatient(@PathVariable String id, RedirectAttributes ra) {
        patientService.deletePatient(id);
        ra.addFlashAttribute("success", "Patient deleted successfully!");
        return "redirect:/patients";
    }
}
