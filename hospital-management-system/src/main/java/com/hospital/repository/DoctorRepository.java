package com.hospital.repository;

import com.hospital.entity.Doctor;
import com.hospital.enums.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    Optional<Doctor> findByEmail(String email);

    List<Doctor> findBySpecialty(Specialty specialty);

    List<Doctor> findByAvailableTrue();

    List<Doctor> findByNameContainingIgnoreCase(String name);

    boolean existsByEmail(String email);
}