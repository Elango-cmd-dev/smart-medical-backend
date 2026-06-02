package com.elan.medical_application.service.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.elan.medical_application.service.EmailService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Override
    public void sendEmail(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }

    @Override
    public void sendOtpEmail(String to, String otp) {
        String subject = "Your OTP Verification Code";
        String body = "Dear user,\n\nYour OTP code is: " + otp + 
                      "\n\nThis code will expire in 10 minutes.\n\nRegards,\nSmart Medical System";
        sendEmail(to, subject, body);
    }

    @Override
    public void sendAppointmentConfirmation(String to, String doctorName, String date, String time) {
        String subject = "Appointment Confirmation";
        String body = "Hello,\n\nYour appointment with Dr. " + doctorName + 
                      " is confirmed for " + date + " at " + time + 
                      ".\n\nThank you for choosing our service!\n\nSmart Medical System";
        sendEmail(to, subject, body);
    }
}
