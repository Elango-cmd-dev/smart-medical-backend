package com.elan.medical_application.service;

public interface EmailService {
    void sendEmail(String to, String subject, String body);
    void sendOtpEmail(String to, String otp);
    void sendAppointmentConfirmation(String to, String doctorName, String date, String time);
}


