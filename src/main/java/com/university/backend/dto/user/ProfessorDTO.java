package com.university.backend.dto.user;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class ProfessorDTO {
    private UUID id;
    private String name;
    private String email;
    private String staffNumber;
    private String languages;
    private Integer yearsOfExperience;
    private Boolean active;
    private String avatar;
    private List<UUID> courseIds;
    private String password;
}
