package com.hospital.mission2.controller;

import com.hospital.mission2.entity.Inventory;
import com.hospital.mission2.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("")
    public String listInventory(Model model) {
        model.addAttribute("items", inventoryService.getAllInventory());
        model.addAttribute("item", new Inventory());
        return "inventory";
    }

    @PostMapping("")
    public String createInventory(@ModelAttribute("item") Inventory inventory, RedirectAttributes ra) {
        inventoryService.createInventory(inventory);
        ra.addFlashAttribute("success", "Item added successfully!");
        return "redirect:/inventory";
    }

    @GetMapping("/{id}/edit")
    public String editInventory(@PathVariable String id, Model model) {
        model.addAttribute("items", inventoryService.getAllInventory());
        model.addAttribute("item", inventoryService.getInventoryById(id).orElse(new Inventory()));
        model.addAttribute("editMode", true);
        model.addAttribute("editId", id);
        return "inventory";
    }

    @PostMapping("/{id}")
    public String updateInventory(@PathVariable String id, @ModelAttribute("item") Inventory inventory, RedirectAttributes ra) {
        inventoryService.updateInventory(id, inventory);
        ra.addFlashAttribute("success", "Item updated successfully!");
        return "redirect:/inventory";
    }

    @GetMapping("/{id}/delete")
    public String deleteInventory(@PathVariable String id, RedirectAttributes ra) {
        inventoryService.deleteInventory(id);
        ra.addFlashAttribute("success", "Item deleted successfully!");
        return "redirect:/inventory";
    }
}
