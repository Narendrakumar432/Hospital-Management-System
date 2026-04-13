package com.hospital.service;

import com.hospital.dto.PatientRequest;
import com.hospital.dto.PatientResponse;
import com.hospital.entity.Patient;
import com.hospital.enums.Disease;
import com.hospital.exception.DuplicateEmailException;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private EmailService emailService;

    // CREATE
    public PatientResponse createPatient(PatientRequest request) {
        if (patientRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(
                "Email already exists: " + request.getEmail());
        }
        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setPhone(request.getPhone());
        patient.setAddress(request.getAddress());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setDisease(request.getDisease());

        Patient saved = patientRepository.save(patient);

        // Send welcome email
        try {
            emailService.sendPatientWelcomeEmail(
                saved.getEmail(),
                saved.getName());
            System.out.println("Welcome email sent to: " + saved.getEmail());
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return convertToResponse(saved);
    }

    // GET ALL
    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // GET BY ID
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with id: " + id));
        return convertToResponse(patient);
    }

    // UPDATE
    public PatientResponse updatePatient(Long id, PatientRequest request) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with id: " + id));

        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setPhone(request.getPhone());
        patient.setAddress(request.getAddress());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setDisease(request.getDisease());

        Patient updated = patientRepository.save(patient);
        return convertToResponse(updated);
    }

    // DELETE
    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                "Patient not found with id: " + id);
        }
        patientRepository.deleteById(id);
    }

    // SEARCH BY DISEASE
    public List<PatientResponse> getPatientsByDisease(Disease disease) {
        return patientRepository.findByDisease(disease)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // SEARCH BY NAME
    public List<PatientResponse> searchPatientsByName(String name) {
        return patientRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // CONVERT Entity → Response DTO
    private PatientResponse convertToResponse(Patient patient) {
        PatientResponse response = new PatientResponse();
        response.setId(patient.getId());
        response.setName(patient.getName());
        response.setEmail(patient.getEmail());
        response.setPhone(patient.getPhone());
        response.setAddress(patient.getAddress());
        response.setDateOfBirth(patient.getDateOfBirth());
        response.setDisease(patient.getDisease());
        return response;
    }
}