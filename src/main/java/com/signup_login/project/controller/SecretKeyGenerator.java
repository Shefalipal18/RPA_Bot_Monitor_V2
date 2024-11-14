package com.signup_login.project.controller;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.Data;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

@Component
@Data
public class SecretKeyGenerator {

    private String secretKey;

    // Method to generate a new secure random secret key
    private String generateSecretKey() {
        try {
            SecureRandom secureRandom = SecureRandom.getInstanceStrong();
            byte[] randomBytes = new byte[32]; // 256-bit key
            secureRandom.nextBytes(randomBytes);
            return Base64.getEncoder().encodeToString(randomBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Secure random algorithm not available", e);
        }
    }
    @Scheduled(fixedRate = 3600000) 
    public void refreshSecretKey() {
        this.secretKey = generateSecretKey();
        System.out.println("New Secret Key Generated: " + secretKey);
    }
}

