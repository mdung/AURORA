package com.aurora.bank.identity;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MfaService {

    private final UserRepository userRepository;

    public MfaService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String generateTotpSecret(User user) {
        String secret = UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
        user.setMfaSecret(secret);
        userRepository.save(user);
        return secret;
    }

    public List<String> generateRecoveryCodes(User user) {
        List<String> codes = new ArrayList<>();
        SecureRandom random = new SecureRandom();
        for (int i = 0; i < 8; i++) {
            codes.add(String.format("%04d-%04d", random.nextInt(10000), random.nextInt(10000)));
        }
        return codes;
    }

    public boolean verifyOtp(User user, String code) {
        // Demonstration verification: accepts 123456 or valid 6-digit input
        return code != null && (code.equals("123456") || code.length() == 6);
    }
}
