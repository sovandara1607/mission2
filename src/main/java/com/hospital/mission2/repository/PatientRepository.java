package com.hospital.mission2.repository;

import com.hospital.mission2.entity.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends MongoRepository<Patient, String> {

    @Nullable
    @Query("{ 'first_name': ?0 }")
    Patient findByFirst_name(String firstName);

    @Query("{ 'last_name': ?0 }")
    List<Patient> findByLast_name(String lastName);
}
