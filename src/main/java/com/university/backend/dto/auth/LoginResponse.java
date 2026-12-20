package com.university.backend.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data @AllArgsConstructor
public class LoginResponse {
    private String token;
    private String tokenType = "Bearer";
    private UUID id;
    private String name;
    private String email;
    private String role;
    private String avatar;

    public LoginResponse(String token, UUID id, String name, String email, String role, String avatar) {
        this.token = token;
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.avatar = avatar;
    }
}
