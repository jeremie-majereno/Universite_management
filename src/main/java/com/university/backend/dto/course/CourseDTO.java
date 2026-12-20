package com.university.backend.dto.course;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class CourseDTO {
    private UUID id;
    private String code;
    private String name;
    private String description;
    private String syllabus;
    private UUID professorId;
    private String professorName;
    private List<BookDTO> books;
    private List<LabDTO> labs;
    private List<VideoDTO> videos;
}
