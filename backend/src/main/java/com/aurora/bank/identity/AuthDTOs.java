package com.aurora.bank.identity;

import java.time.Instant;
import java.util.Set;

public class AuthDTOs {

    public static class LoginRequest {
        private String usernameOrEmail;
        private String password;
        private String otpCode;

        public String getUsernameOrEmail() { return usernameOrEmail; }
        public void setUsernameOrEmail(String usernameOrEmail) { this.usernameOrEmail = usernameOrEmail; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getOtpCode() { return otpCode; }
        public void setOtpCode(String otpCode) { this.otpCode = otpCode; }
    }

    public static class LoginResponse {
        private String accessToken;
        private String refreshToken;
        private boolean mfaRequired;
        private UserInfo user;

        public LoginResponse(String accessToken, String refreshToken, boolean mfaRequired, UserInfo user) {
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
            this.mfaRequired = mfaRequired;
            this.user = user;
        }

        public String getAccessToken() { return accessToken; }
        public String getRefreshToken() { return refreshToken; }
        public boolean isMfaRequired() { return mfaRequired; }
        public UserInfo getUser() { return user; }
    }

    public static class UserInfo {
        private Long id;
        private String email;
        private String username;
        private String fullName;
        private String jobTitle;
        private Long legalEntityId;
        private String legalEntityName;
        private Set<String> roles;
        private Set<String> permissions;
        private String preferredLanguage;
        private String preferredTheme;

        public UserInfo(User user) {
            this.id = user.getId();
            this.email = user.getEmail();
            this.username = user.getUsername();
            this.fullName = user.getFullName();
            this.jobTitle = user.getJobTitle();
            if (user.getPrimaryLegalEntity() != null) {
                this.legalEntityId = user.getPrimaryLegalEntity().getId();
                this.legalEntityName = user.getPrimaryLegalEntity().getName();
            }
            this.preferredLanguage = user.getPreferredLanguage();
            this.preferredTheme = user.getPreferredTheme();
        }

        public Long getId() { return id; }
        public String getEmail() { return email; }
        public String getUsername() { return username; }
        public String getFullName() { return fullName; }
        public String getJobTitle() { return jobTitle; }
        public Long getLegalEntityId() { return legalEntityId; }
        public String getLegalEntityName() { return legalEntityName; }
        public Set<String> getRoles() { return roles; }
        public void setRoles(Set<String> roles) { this.roles = roles; }
        public Set<String> getPermissions() { return permissions; }
        public void setPermissions(Set<String> permissions) { this.permissions = permissions; }
        public String getPreferredLanguage() { return preferredLanguage; }
        public String getPreferredTheme() { return preferredTheme; }
    }

    public static class ForgotPasswordRequest {
        private String email;
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class ResetPasswordRequest {
        private String token;
        private String newPassword;
        public String getToken() { return token; }
        public void setToken(String token) { this.token = token; }
        public String getNewPassword() { return newPassword; }
        public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
    }

    public static class ChangePasswordRequest {
        private String currentPassword;
        private String newPassword;
        public String getCurrentPassword() { return currentPassword; }
        public void setCurrentPassword(String currentPassword) { this.currentPassword = currentPassword; }
        public String getNewPassword() { return newPassword; }
        public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
    }

    public static class PreferenceUpdateRequest {
        private String language;
        private String theme;
        public String getLanguage() { return language; }
        public void setLanguage(String language) { this.language = language; }
        public String getTheme() { return theme; }
        public void setTheme(String theme) { this.theme = theme; }
    }
}
