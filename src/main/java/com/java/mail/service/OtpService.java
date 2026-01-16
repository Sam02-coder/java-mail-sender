package com.java.mail.service;

import com.java.mail.repository.OtpRepository;
import com.java.mail.util.OtpGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otpRepository;

    public int generateOtp() {
        return OtpGenerator.generate();
    }

    public void storeOtp(String email, int otp) {
        otpRepository.save(email, otp);
    }

    public boolean verifyOtp(String email, int otp) {
        Integer storedOtp = otpRepository.get(email);
        return storedOtp != null && storedOtp == otp;
    }
}
