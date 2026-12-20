package com.university.backend.dto.user;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class StudentDTO {
    private UUID id;
    private String name;
    private String email;
    private String studentNumber;
    private String program;
    private Integer year;
    private String avatar;
    private List<UUID> enrolledClassIds;
    private String password;
}
