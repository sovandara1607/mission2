package com.hospital.mission2.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "inventory")
public class Inventory {
    @Id
    private String inventory_id;
    private String item_name;
    private Integer quantity;
    private LocalDate expiration_date;

    public Inventory() {
    }

    public Inventory(String inventory_id, String item_name, Integer quantity, LocalDate expiration_date) {
        this.inventory_id = inventory_id;
        this.item_name = item_name;
        this.quantity = quantity;
        this.expiration_date = expiration_date;
    }

    public String getInventory_id() {
        return inventory_id;
    }

    public void setInventory_id(String inventory_id) {
        this.inventory_id = inventory_id;
    }

    public String getItem_name() {
        return item_name;
    }

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDate getExpiration_date() {
        return expiration_date;
    }

    public void setExpiration_date(LocalDate expiration_date) {
        this.expiration_date = expiration_date;
    }
}
