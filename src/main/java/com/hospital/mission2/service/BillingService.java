package com.hospital.mission2.service;

import com.hospital.mission2.entity.Billing;
import com.hospital.mission2.repository.BillingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillingService {

    @Autowired
    private BillingRepository billingRepository;

    public List<Billing> getAllBillings() {
        return billingRepository.findAll();
    }

    public Optional<Billing> getBillingById(String id) {
        return billingRepository.findById(id);
    }

    public Billing createBilling(Billing billing) {
        return billingRepository.save(billing);
    }

    public Billing updateBilling(String id, Billing billingDetails) {
        return billingRepository.findById(id)
                .map(billing -> {
                    billing.setPatient_id(billingDetails.getPatient_id());
                    billing.setAmount(billingDetails.getAmount());
                    billing.setBilling_date(billingDetails.getBilling_date());
                    billing.setPayment_status(billingDetails.getPayment_status());
                    return billingRepository.save(billing);
                })
                .orElseGet(() -> {
                    billingDetails.setBilling_id(id);
                    return billingRepository.save(billingDetails);
                });
    }

    public void deleteBilling(String id) {
        billingRepository.deleteById(id);
    }
}
