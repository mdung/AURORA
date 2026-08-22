package com.aurora.bank.identity;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth/mfa")
public class MfaController {

    private final MfaService mfaService;
    private final UserRepository userRepository;

    public MfaController(MfaService mfaService, UserRepository userRepository) {
        this.mfaService = mfaService;
        this.userRepository = userRepository;
    }

    @PostMapping("/setup")
    public ApiResponse<Map<String, Object>> setupMfa(@AuthenticationPrincipal User currentUser) {
        User user = userRepository.findById(currentUser.getId()).orElseThrow();
        String secret = mfaService.generateTotpSecret(user);
        List<String> recoveryCodes = mfaService.generateRecoveryCodes(user);

        return ApiResponse.ok(Map.of(
                "secret", secret,
                "qrCodeUri", "otpauth://totp/AURORA:" + user.getEmail() + "?secret=" + secret + "&issuer=AURORA+Corporate+Banking",
                "recoveryCodes", recoveryCodes
        ));
    }

    @PostMapping("/enable")
    public ApiResponse<String> enableMfa(
            @AuthenticationPrincipal User currentUser,
            @RequestBody Map<String, String> body
    ) {
        String code = body.get("code");
        User user = userRepository.findById(currentUser.getId()).orElseThrow();
        if (mfaService.verifyOtp(user, code)) {
            user.setMfaEnabled(true);
            userRepository.save(user);
            return ApiResponse.ok("MFA enabled successfully", "SUCCESS");
        }
        throw new IllegalArgumentException("Invalid OTP verification code.");
    }
}
