package com.hospital.mission2.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "bills")
public class Billing {
    @Id
    private String billing_id;
    private String patient_id;
    private Double amount;
    private LocalDate billing_date;
    private String payment_status;

    public Billing() {
    }

    public Billing(String billing_id, String patient_id, Double amount, LocalDate billing_date, String payment_status) {
        this.billing_id = billing_id;
        this.patient_id = patient_id;
        this.amount = amount;
        this.billing_date = billing_date;
        this.payment_status = payment_status;
    }

    public String getBilling_id() {
        return billing_id;
    }

    public void setBilling_id(String billing_id) {
        this.billing_id = billing_id;
    }

    public String getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(String patient_id) {
        this.patient_id = patient_id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDate getBilling_date() {
        return billing_date;
    }

    public void setBilling_date(LocalDate billing_date) {
        this.billing_date = billing_date;
    }

    public String getPayment_status() {
        return payment_status;
    }

    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }
}
