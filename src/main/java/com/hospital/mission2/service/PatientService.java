package com.hospital.mission2.service;

import com.hospital.mission2.entity.Patient;
import com.hospital.mission2.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Optional<Patient> getPatientById(String id) {
        return patientRepository.findById(id);
    }

    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient updatePatient(String id, Patient patientDetails) {
        return patientRepository.findById(id)
                .map(patient -> {
                    patient.setFirst_name(patientDetails.getFirst_name());
                    patient.setLast_name(patientDetails.getLast_name());
                    patient.setGender(patientDetails.getGender());
                    patient.setAddress(patientDetails.getAddress());
                    patient.setPhone(patientDetails.getPhone());
                    patient.setDob(patientDetails.getDob());
                    patient.setInsuranceInfo(patientDetails.getInsuranceInfo());
                    return patientRepository.save(patient);
                })
                .orElseGet(() -> {
                    patientDetails.setPatient_id(id);
                    return patientRepository.save(patientDetails);
                });
    }

    public void deletePatient(String id) {
        patientRepository.deleteById(id);
    }
}
