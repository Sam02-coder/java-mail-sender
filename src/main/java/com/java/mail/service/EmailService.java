package com.java.mail.service;

import com.java.mail.dto.UserDTO;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendOtpMail(UserDTO dto, int otp) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(dto.getEmail());
            helper.setSubject("Email Verification OTP");

            String prefix = dto.getGender().equalsIgnoreCase("MALE") ? "Mr." : "Ms.";
            helper.setText("""
                <h3>Hello %s %s</h3>
                <h1>%d</h1>
                <p>OTP valid for 1 minute</p>
                """.formatted(prefix, dto.getName(), otp), true);

            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException("Email sending failed", e);
        }
    }
}
