package com.hospital.mission2.entity;

import java.time.LocalDate;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "patients")
public class Patient {
   @Id
   private String patient_id;
   private String first_name;
   private String last_name;
   private String gender;
   private String address;
   private String phone;
   private LocalDate dob;
   private String insuranceInfo;


   public Patient() {
   }

   public Patient(String patient_id, String first_name, String last_name, String gender, String address, String phone, LocalDate dob, String insuranceInfo) {

      this.patient_id = patient_id;
      this.first_name = first_name;
      this.last_name = last_name;
      this.gender = gender;
      this.address = address;
      this.phone = phone;
      this.dob = dob;
      this.insuranceInfo = insuranceInfo;

   }

   public String getPatient_id() {
      return patient_id;
   }
   public void setPatient_id(String patient_id) {
      this.patient_id = patient_id;
   }

   public String getFirst_name() {
      return first_name;
   }

   public void setFirst_name(String first_name) {
      this.first_name = first_name;
   }

   public String getLast_name() {
      return last_name;
   }

   public void setLast_name(String last_name) {
      this.last_name = last_name;
   }

   public String getGender() {
      return gender;
   }

   public void setGender(String gender) {
      this.gender = gender;
   }

   public String getAddress() {
      return address;
   }

   public void setAddress(String address) {
      this.address = address;
   }

   public String getPhone() {
      return phone;
   }

   public void setPhone(String phone) {
      this.phone = phone;
   }

   public LocalDate getDob(){
      return dob;
   }

   public void setDob(LocalDate dob) {
      this.dob = dob;
   }

   public String getInsuranceInfo(){
      return   insuranceInfo;

   }

   public void setInsuranceInfo(String insuranceInfo){
      this.insuranceInfo = insuranceInfo;
   }
}
