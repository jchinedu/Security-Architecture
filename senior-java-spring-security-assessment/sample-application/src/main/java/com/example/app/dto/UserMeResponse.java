package com.example.app.dto;

import java.util.List;

public class UserMeResponse {
    private final Long userId;
    private final String username;
    private final List<String> roles;

    public UserMeResponse(Long userId, String username, List<String> roles) {
        this.userId = userId;
        this.username = username;
        this.roles = roles;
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
}
