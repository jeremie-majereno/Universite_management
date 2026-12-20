package com.university.backend.dto.schedule;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
public class ExamDTO {
    private UUID id;
    private UUID courseId;
    private String courseCode;
    private String courseName;
    private UUID classGroupId;
    private String classGroupName;
    private LocalDate date;
    private LocalTime time;
    private String room;
    private String subject;
}
