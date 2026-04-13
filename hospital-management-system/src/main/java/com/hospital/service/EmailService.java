package com.hospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    // Send simple email
    public void sendEmail(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }

    // Welcome email for Patient
    public void sendPatientWelcomeEmail(String to, String name) {
        String subject = "Welcome to Hospital Management System!";
        String body = "Dear " + name + ",\n\n"
                + "Welcome to our Hospital Management System!\n"
                + "Your patient account has been created successfully.\n\n"
                + "You can now:\n"
                + "- Book appointments with our doctors\n"
                + "- View your medical records\n"
                + "- Track your health status\n\n"
                + "Thank you for trusting us with your health!\n\n"
                + "Best Regards,\n"
                + "Hospital Management Team";
        sendEmail(to, subject, body);
    }

    // Welcome email for Doctor
    public void sendDoctorWelcomeEmail(String to, String name, String specialty) {
        String subject = "Welcome to Hospital Management System - Doctor Portal";
        String body = "Dear Dr. " + name + ",\n\n"
                + "Welcome to our Hospital Management System!\n"
                + "Your doctor account has been created successfully.\n\n"
                + "Specialty: " + specialty + "\n\n"
                + "You can now:\n"
                + "- View your appointments\n"
                + "- Manage patient records\n"
                + "- Update your availability\n\n"
                + "Thank you for joining our medical team!\n\n"
                + "Best Regards,\n"
                + "Hospital Management Team";
        sendEmail(to, subject, body);
    }

    // Appointment confirmation email
    public void sendAppointmentConfirmationEmail(
            String to, String patientName, String doctorName, String date) {
        String subject = "Appointment Confirmation - Hospital Management System";
        String body = "Dear " + patientName + ",\n\n"
                + "Your appointment has been confirmed!\n\n"
                + "Appointment Details:\n"
                + "Doctor: Dr. " + doctorName + "\n"
                + "Date: " + date + "\n\n"
                + "Please arrive 10 minutes before your appointment.\n"
                + "Bring your medical records if any.\n\n"
                + "Best Regards,\n"
                + "Hospital Management Team";
        sendEmail(to, subject, body);
    }

    // Appointment cancellation email
    public void sendAppointmentCancellationEmail(
            String to, String patientName, String doctorName) {
        String subject = "Appointment Cancelled - Hospital Management System";
        String body = "Dear " + patientName + ",\n\n"
                + "Your appointment with Dr. " + doctorName 
                + " has been cancelled.\n\n"
                + "Please contact us to reschedule.\n\n"
                + "Best Regards,\n"
                + "Hospital Management Team";
        sendEmail(to, subject, body);
    }
}