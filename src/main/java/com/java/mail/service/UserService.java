package com.java.mail.service;

import com.java.mail.dto.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final EmailService emailService;
    private final OtpService otpService;

    public void sendOtp(UserDTO dto) {
        int otp = otpService.generateOtp();
        otpService.storeOtp(dto.getEmail(), otp);
        emailService.sendOtpMail(dto, otp);
    }

    public boolean verifyOtp(String email, int otp) {
        return otpService.verifyOtp(email, otp);
    }
}
