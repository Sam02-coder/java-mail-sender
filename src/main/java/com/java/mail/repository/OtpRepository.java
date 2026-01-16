package com.java.mail.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

@Repository
@RequiredArgsConstructor
public class OtpRepository {

    private final StringRedisTemplate redisTemplate;

    public void save(String email, int otp) {
        redisTemplate.opsForValue()
                .set(email, String.valueOf(otp), Duration.ofMinutes(1));
    }

    public Integer get(String email) {
        String otp = redisTemplate.opsForValue().get(email);
        return otp != null ? Integer.parseInt(otp) : null;
    }
}
