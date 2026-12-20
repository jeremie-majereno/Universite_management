package com.university.backend.dto.course;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class ClassGroupDTO {
    private UUID id;
    private String name;
    private UUID courseId;
    private String courseName;
    private String courseCode;
    private UUID professorId;
    private String professorName;
    private List<UUID> studentIds;
}
