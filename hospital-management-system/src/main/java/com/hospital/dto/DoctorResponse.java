package com.hospital.dto;

import com.hospital.enums.Specialty;

public class DoctorResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private Specialty specialty;
    private Integer experienceYears;
    private boolean available;

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Specialty getSpecialty() { return specialty; }
    public Integer getExperienceYears() { return experienceYears; }
    public boolean isAvailable() { return available; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setSpecialty(Specialty specialty) { this.specialty = specialty; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }
    public void setAvailable(boolean available) { this.available = available; }
}