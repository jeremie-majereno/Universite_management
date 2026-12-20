package com.university.backend.dto.user;

import lombok.Data;

@Data
public class UpdateProfileRequest {
    private String name;
    private String avatar;
    private String currentPassword;
    private String newPassword;
    // Professor-specific
    private String languages;
    private Integer yearsOfExperience;
}
