package com.hospital.dto;

import com.hospital.enums.Specialty;
import jakarta.validation.constraints.*;

public class DoctorRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone is required")
    private String phone;

    @NotNull(message = "Specialty is required")
    private Specialty specialty;

    @NotNull(message = "Experience is required")
    private Integer experienceYears;

    // Getters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Specialty getSpecialty() { return specialty; }
    public Integer getExperienceYears() { return experienceYears; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setSpecialty(Specialty specialty) { this.specialty = specialty; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }
}