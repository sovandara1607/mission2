package com.hospital.mission2.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.hospital.mission2.entity.Appointment;

@Repository
public interface AppointmentRepository extends MongoRepository<Appointment, String> {
    
}
