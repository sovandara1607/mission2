package com.hospital.mission2.controller;

import com.hospital.mission2.entity.Doctor;
import com.hospital.mission2.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("")
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("doctor", new Doctor());
        return "doctors";
    }

    @PostMapping("")
    public String createDoctor(@ModelAttribute Doctor doctor, RedirectAttributes ra) {
        doctorService.createDoctor(doctor);
        ra.addFlashAttribute("success", "Doctor created successfully!");
        return "redirect:/doctors";
    }

    @GetMapping("/{id}/edit")
    public String editDoctor(@PathVariable String id, Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("doctor", doctorService.getDoctorById(id).orElse(new Doctor()));
        model.addAttribute("editMode", true);
        model.addAttribute("editId", id);
        return "doctors";
    }

    @PostMapping("/{id}")
    public String updateDoctor(@PathVariable String id, @ModelAttribute Doctor doctor, RedirectAttributes ra) {
        doctorService.updateDoctor(id, doctor);
        ra.addFlashAttribute("success", "Doctor updated successfully!");
        return "redirect:/doctors";
    }

    @GetMapping("/{id}/delete")
    public String deleteDoctor(@PathVariable String id, RedirectAttributes ra) {
        doctorService.deleteDoctor(id);
        ra.addFlashAttribute("success", "Doctor deleted successfully!");
        return "redirect:/doctors";
    }
}
