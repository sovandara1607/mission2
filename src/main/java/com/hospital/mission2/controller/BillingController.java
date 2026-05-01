package com.hospital.mission2.controller;

import com.hospital.mission2.entity.Billing;
import com.hospital.mission2.entity.Patient;
import com.hospital.mission2.service.BillingService;
import com.hospital.mission2.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/billings")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @Autowired
    private PatientService patientService;

    @GetMapping("")
    public String listBillings(Model model) {
        model.addAttribute("billings", billingService.getAllBillings());
        model.addAttribute("billing", new Billing());
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("patientNames", buildPatientNameMap());
        return "billings";
    }

    @PostMapping("")
    public String createBilling(@ModelAttribute Billing billing, RedirectAttributes ra) {
        billingService.createBilling(billing);
        ra.addFlashAttribute("success", "Bill created successfully!");
        return "redirect:/billings";
    }

    @GetMapping("/{id}/edit")
    public String editBilling(@PathVariable String id, Model model) {
        model.addAttribute("billings", billingService.getAllBillings());
        model.addAttribute("billing", billingService.getBillingById(id).orElse(new Billing()));
        model.addAttribute("patients", patientService.getAllPatients());
        model.addAttribute("patientNames", buildPatientNameMap());
        model.addAttribute("editMode", true);
        model.addAttribute("editId", id);
        return "billings";
    }

    @PostMapping("/{id}")
    public String updateBilling(@PathVariable String id, @ModelAttribute Billing billing, RedirectAttributes ra) {
        billingService.updateBilling(id, billing);
        ra.addFlashAttribute("success", "Bill updated successfully!");
        return "redirect:/billings";
    }

    @GetMapping("/{id}/delete")
    public String deleteBilling(@PathVariable String id, RedirectAttributes ra) {
        billingService.deleteBilling(id);
        ra.addFlashAttribute("success", "Bill deleted successfully!");
        return "redirect:/billings";
    }

    private Map<String, String> buildPatientNameMap() {
        return patientService.getAllPatients().stream()
                .collect(Collectors.toMap(
                        Patient::getPatient_id,
                        p -> p.getFirst_name() + " " + p.getLast_name()
                ));
    }
}