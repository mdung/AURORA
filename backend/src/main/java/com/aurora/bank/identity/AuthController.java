package com.aurora.bank.identity;

import com.aurora.bank.audit.AuditService;
import com.aurora.bank.notification.BrevoEmailService;
import com.aurora.bank.shared.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final UserSessionRepository sessionRepository;
    private final PasswordResetTokenRepository resetTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final BrevoEmailService emailService;
    private final AuditService auditService;

    public AuthController(
            UserRepository userRepository,
            UserSessionRepository sessionRepository,
            PasswordResetTokenRepository resetTokenRepository,
            PasswordEncoder passwordEncoder,
            JwtProvider jwtProvider,
            BrevoEmailService emailService,
            AuditService auditService
    ) {
        this.userRepository = userRepository;
        this.sessionRepository = sessionRepository;
        this.resetTokenRepository = resetTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtProvider = jwtProvider;
        this.emailService = emailService;
        this.auditService = auditService;
    }

    @PostMapping("/login")
    public ApiResponse<AuthDTOs.LoginResponse> login(@RequestBody AuthDTOs.LoginRequest req, HttpServletRequest request) {
        User user = userRepository.findByUsernameOrEmail(req.getUsernameOrEmail(), req.getUsernameOrEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!user.isEnabled() || !user.isAccountNonLocked()) {
            throw new BadCredentialsException("Account is locked or disabled.");
        }

        if (!passwordEncoder.matches(req.getPassword(), user.getPasswordHash())) {
            user.setFailedLoginAttempts(user.getFailedLoginAttempts() + 1);
            if (user.getFailedLoginAttempts() >= 5) {
                user.setAccountNonLocked(false);
            }
            userRepository.save(user);
            auditService.log(user.getId(), "LOGIN_FAILED", "User", user.getId().toString(), "Failed login attempt");
            throw new BadCredentialsException("Invalid username or password");
        }

        user.setFailedLoginAttempts(0);
        user.setLastLoginAt(Instant.now());
        userRepository.save(user);

        String accessToken = jwtProvider.generateAccessToken(user);
        String refreshToken = UUID.randomUUID().toString();

        UserSession session = new UserSession(
                user.getId(),
                refreshToken,
                request.getRemoteAddr(),
                request.getHeader("User-Agent"),
                "Web Desktop",
                Instant.now().plus(7, ChronoUnit.DAYS)
        );
        sessionRepository.save(session);

        auditService.log(user.getId(), "LOGIN_SUCCESS", "User", user.getId().toString(), "Successful user login");

        AuthDTOs.UserInfo userInfo = new AuthDTOs.UserInfo(user);
        Set<String> roles = user.getRoles().stream().map(r -> r.getName()).collect(Collectors.toSet());
        Set<String> permissions = user.getRoles().stream()
                .flatMap(r -> r.getPermissions().stream())
                .collect(Collectors.toSet());
        userInfo.setRoles(roles);
        userInfo.setPermissions(permissions);

        return ApiResponse.ok(new AuthDTOs.LoginResponse(accessToken, refreshToken, user.isMfaEnabled(), userInfo));
    }

    @PostMapping("/forgot-password")
    public ApiResponse<String> forgotPassword(@RequestBody AuthDTOs.ForgotPasswordRequest req) {
        userRepository.findByEmail(req.getEmail()).ifPresent(user -> {
            String token = UUID.randomUUID().toString();
            PasswordResetToken resetToken = new PasswordResetToken(token, user.getEmail(), Instant.now().plus(1, ChronoUnit.HOURS));
            resetTokenRepository.save(resetToken);

            emailService.sendPasswordResetEmail(user.getEmail(), user.getFullName(), token);
            auditService.log(user.getId(), "FORGOT_PASSWORD_REQUESTED", "User", user.getId().toString(), "Reset token generated");
        });

        return ApiResponse.ok("If an account matches that email, a password reset link has been dispatched.", "SUCCESS");
    }

    @PostMapping("/reset-password")
    public ApiResponse<String> resetPassword(@RequestBody AuthDTOs.ResetPasswordRequest req) {
        PasswordResetToken resetToken = resetTokenRepository.findByToken(req.getToken())
                .orElseThrow(() -> new IllegalArgumentException("Invalid or expired password reset token."));

        if (resetToken.isUsed() || resetToken.getExpiresAt().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Token has already been used or has expired.");
        }

        User user = userRepository.findByEmail(resetToken.getUserEmail())
                .orElseThrow(() -> new IllegalArgumentException("Associated user account not found."));

        user.setPasswordHash(passwordEncoder.encode(req.getNewPassword()));
        userRepository.save(user);

        resetToken.setUsed(true);
        resetTokenRepository.save(resetToken);

        auditService.log(user.getId(), "PASSWORD_RESET_COMPLETED", "User", user.getId().toString(), "Password reset via token");

        return ApiResponse.ok("Password reset successfully. You may now log in.", "SUCCESS");
    }

    @GetMapping("/me")
    public ApiResponse<AuthDTOs.UserInfo> getCurrentUser(@AuthenticationPrincipal User user) {
        if (user == null) {
            throw new BadCredentialsException("Not authenticated");
        }
        User freshUser = userRepository.findById(user.getId()).orElse(user);
        AuthDTOs.UserInfo userInfo = new AuthDTOs.UserInfo(freshUser);
        Set<String> roles = freshUser.getRoles().stream().map(r -> r.getName()).collect(Collectors.toSet());
        Set<String> permissions = freshUser.getRoles().stream()
                .flatMap(r -> r.getPermissions().stream())
                .collect(Collectors.toSet());
        userInfo.setRoles(roles);
        userInfo.setPermissions(permissions);

        return ApiResponse.ok(userInfo);
    }

    @PutMapping("/preferences")
    public ApiResponse<AuthDTOs.UserInfo> updatePreferences(
            @AuthenticationPrincipal User currentUser,
            @RequestBody AuthDTOs.PreferenceUpdateRequest req
    ) {
        User user = userRepository.findById(currentUser.getId()).orElseThrow();
        if (req.getLanguage() != null) user.setPreferredLanguage(req.getLanguage());
        if (req.getTheme() != null) user.setPreferredTheme(req.getTheme());
        userRepository.save(user);

        return getCurrentUser(user);
    }

    @GetMapping("/sessions")
    public ApiResponse<List<UserSession>> getActiveSessions(@AuthenticationPrincipal User user) {
        return ApiResponse.ok(sessionRepository.findByUserIdAndRevokedFalse(user.getId()));
    }
}
