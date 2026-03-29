package com.example.app.dto;

import java.util.List;

public class LoginResponse {
    private final Long userId;
    private final String username;
    private final List<String> roles;
    private final String token;
    private final long expiresInMillis;

    public LoginResponse(Long userId, String username, List<String> roles, String token, long expiresInMillis) {
        this.userId = userId;
        this.username = username;
        this.roles = roles;
        this.token = token;
        this.expiresInMillis = expiresInMillis;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public List<String> getRoles() {
        return roles;
    }

    public String getToken() {
        return token;
    }

    public long getExpiresInMillis() {
        return expiresInMillis;
    }
}
