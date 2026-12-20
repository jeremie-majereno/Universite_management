package com.university.backend.dto.course;

import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class LabDTO {
    private UUID id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private String fileUrl;
    private UUID courseId;
}
