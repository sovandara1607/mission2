package com.hospital.mission2.service;

import com.hospital.mission2.entity.Doctor;
import com.hospital.mission2.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

   @Autowired
   private DoctorRepository doctorRepository;

   public List<Doctor> getAllDoctors() {
      return doctorRepository.findAll();
   }

   public Optional<Doctor> getDoctorById(String id) {
      return doctorRepository.findById(id);
   }

   public Doctor createDoctor(Doctor doctor) {
      return doctorRepository.save(doctor);
   }

   public Doctor updateDoctor(String id, Doctor doctorDetails) {
      return doctorRepository.findById(id)
            .map(doctor -> {
               doctor.setFirst_name(doctorDetails.getFirst_name());
               doctor.setLast_name(doctorDetails.getLast_name());
               doctor.setSpecialization(doctorDetails.getSpecialization());
               doctor.setLicense_number(doctorDetails.getLicense_number());
               doctor.setEmail(doctorDetails.getEmail());
               doctor.setPhone(doctorDetails.getPhone());
               doctor.setDepartment(doctorDetails.getDepartment());
               return doctorRepository.save(doctor);
            })
            .orElseGet(() -> {
               doctorDetails.setDoctor_id(id);
               return doctorRepository.save(doctorDetails);
            });
   }

   public void deleteDoctor(String id) {
      doctorRepository.deleteById(id);
   }
}
