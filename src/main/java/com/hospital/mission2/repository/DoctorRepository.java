package com.hospital.mission2.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.hospital.mission2.entity.Doctor;

import java.util.List;

@Repository
public interface DoctorRepository extends MongoRepository<Doctor, String> {

    @Query("{ 'first_name': ?0 }")
    Doctor findByFirst_name(String firstName);

    @Query("{ 'last_name': ?0 }")
    List<Doctor> findByLast_name(String lastName);
}
