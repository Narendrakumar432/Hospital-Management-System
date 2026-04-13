package com.hospital.entity;

import com.hospital.enums.Specialty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Phone is required")
    @Column(nullable = false)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Specialty specialty;

    @Column(nullable = false)
    private Integer experienceYears;

    @Column(nullable = false)
    private boolean available = true;

    // Default Constructor
    public Doctor() {}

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