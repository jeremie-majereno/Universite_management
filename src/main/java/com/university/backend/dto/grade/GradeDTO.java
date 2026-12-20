package com.university.backend.dto.grade;

import lombok.Data;

import java.util.UUID;

@Data
public class GradeDTO {
    private UUID id;
    private UUID studentId;
    private String studentName;
    private UUID courseId;
    private String courseName;
    private String courseCode;
    private Double cc;
    private Double lab;
    private Double exam;
    private Double average;
}
