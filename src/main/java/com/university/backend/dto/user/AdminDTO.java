package com.university.backend.dto.user;

import lombok.Data;

import java.util.UUID;

@Data
public class AdminDTO {
    private UUID id;
    private String name;
    private String email;
    private String adminNumber;
    private String avatar;
    private String password;
}
