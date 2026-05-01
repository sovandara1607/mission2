package com.hospital.mission2.service;

import com.hospital.mission2.entity.Inventory;
import com.hospital.mission2.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Optional<Inventory> getInventoryById(String id) {
        return inventoryRepository.findById(id);
    }

    public Inventory createInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    public Inventory updateInventory(String id, Inventory inventoryDetails) {
        return inventoryRepository.findById(id)
                .map(inventory -> {
                    inventory.setItem_name(inventoryDetails.getItem_name());
                    inventory.setQuantity(inventoryDetails.getQuantity());
                    inventory.setExpiration_date(inventoryDetails.getExpiration_date());
                    return inventoryRepository.save(inventory);
                })
                .orElseGet(() -> {
                    inventoryDetails.setInventory_id(id);
                    return inventoryRepository.save(inventoryDetails);
                });
    }

    public void deleteInventory(String id) {
        inventoryRepository.deleteById(id);
    }
}
