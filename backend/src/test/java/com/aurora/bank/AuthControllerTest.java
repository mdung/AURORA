package com.aurora.bank;

import com.aurora.bank.identity.User;
import com.aurora.bank.identity.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("demo")
@Transactional
public class AuthControllerTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    @DisplayName("Verify User Authentication & BCrypt Password Matching")
    void testUserAuthentication() {
        Optional<User> userOpt = userRepository.findByEmail("accountant@aurora-demo.com");
        assertTrue(userOpt.isPresent());

        User user = userOpt.get();
        assertTrue(passwordEncoder.matches("Demo@123456", user.getPasswordHash()));
        assertTrue(user.isEnabled());
    }

    @Test
    @DisplayName("Verify Invalid Password Authentication Failure")
    void testInvalidPasswordFailure() {
        Optional<User> userOpt = userRepository.findByEmail("accountant@aurora-demo.com");
        assertTrue(userOpt.isPresent());

        User user = userOpt.get();
        assertFalse(passwordEncoder.matches("WrongPassword123", user.getPasswordHash()));
    }
}
