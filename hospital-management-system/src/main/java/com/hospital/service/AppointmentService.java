package com.hospital.service;

import com.hospital.dto.AppointmentRequest;
import com.hospital.dto.AppointmentResponse;
import com.hospital.entity.Appointment;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;
import com.hospital.enums.AppointmentStatus;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private EmailService emailService;

    // BOOK APPOINTMENT
    public AppointmentResponse bookAppointment(AppointmentRequest request) {

        // Find patient
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with id: " + request.getPatientId()));

        // Find doctor
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor not found with id: " + request.getDoctorId()));

        // Check if doctor is available
        if (!doctor.isAvailable()) {
            throw new RuntimeException(
                "Doctor " + doctor.getName() + " is not available!");
        }

        // Check if slot already booked
        boolean slotTaken = appointmentRepository
                .existsByDoctorIdAndAppointmentDateAndAppointmentTime(
                        request.getDoctorId(),
                        request.getAppointmentDate(),
                        request.getAppointmentTime());

        if (slotTaken) {
            throw new RuntimeException(
                "This time slot is already booked! Please choose another time.");
        }

        // Create appointment
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setStatus(AppointmentStatus.CONFIRMED);
        appointment.setReason(request.getReason());
        appointment.setNotes(request.getNotes());

        Appointment saved = appointmentRepository.save(appointment);

        // Send confirmation email
        try {
            emailService.sendAppointmentConfirmationEmail(
                    patient.getEmail(),
                    patient.getName(),
                    doctor.getName(),
                    request.getAppointmentDate().toString()
                            + " at " + request.getAppointmentTime().toString());
            System.out.println("Appointment confirmation email sent to: "
                    + patient.getEmail());
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return convertToResponse(saved);
    }

    // GET ALL APPOINTMENTS
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // GET APPOINTMENT BY ID
    public AppointmentResponse getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with id: " + id));
        return convertToResponse(appointment);
    }

    // GET APPOINTMENTS BY PATIENT
    public List<AppointmentResponse> getAppointmentsByPatient(Long patientId) {
        if (!patientRepository.existsById(patientId)) {
            throw new ResourceNotFoundException(
                "Patient not found with id: " + patientId);
        }
        return appointmentRepository.findByPatientId(patientId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // GET APPOINTMENTS BY DOCTOR
    public List<AppointmentResponse> getAppointmentsByDoctor(Long doctorId) {
        if (!doctorRepository.existsById(doctorId)) {
            throw new ResourceNotFoundException(
                "Doctor not found with id: " + doctorId);
        }
        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // GET APPOINTMENTS BY DATE
    public List<AppointmentResponse> getAppointmentsByDate(LocalDate date) {
        return appointmentRepository.findByAppointmentDate(date)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // CANCEL APPOINTMENT
    public AppointmentResponse cancelAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with id: " + id));

        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new RuntimeException("Appointment is already cancelled!");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        Appointment updated = appointmentRepository.save(appointment);

        // Send cancellation email
        try {
            emailService.sendAppointmentCancellationEmail(
                    appointment.getPatient().getEmail(),
                    appointment.getPatient().getName(),
                    appointment.getDoctor().getName());
            System.out.println("Cancellation email sent!");
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return convertToResponse(updated);
    }

    // COMPLETE APPOINTMENT
    public AppointmentResponse completeAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with id: " + id));

        appointment.setStatus(AppointmentStatus.COMPLETED);
        Appointment updated = appointmentRepository.save(appointment);
        return convertToResponse(updated);
    }

    // CONVERT Entity → Response DTO
    private AppointmentResponse convertToResponse(Appointment appointment) {
        AppointmentResponse response = new AppointmentResponse();
        response.setId(appointment.getId());
        response.setPatientId(appointment.getPatient().getId());
        response.setPatientName(appointment.getPatient().getName());
        response.setDoctorId(appointment.getDoctor().getId());
        response.setDoctorName(appointment.getDoctor().getName());
        response.setSpecialty(appointment.getDoctor().getSpecialty().name());
        response.setAppointmentDate(appointment.getAppointmentDate());
        response.setAppointmentTime(appointment.getAppointmentTime());
        response.setStatus(appointment.getStatus());
        response.setReason(appointment.getReason());
        response.setNotes(appointment.getNotes());
        return response;
    }
}