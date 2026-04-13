package com.hospital.repository;

import com.hospital.entity.Patient;
import com.hospital.enums.Disease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByEmail(String email);

    List<Patient> findByDisease(Disease disease);

    List<Patient> findByNameContainingIgnoreCase(String name);

    boolean existsByEmail(String email);
}