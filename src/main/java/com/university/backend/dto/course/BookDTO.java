package com.university.backend.dto.course;

import lombok.Data;

import java.util.UUID;

@Data
public class BookDTO {
    private UUID id;
    private String title;
    private String author;
    private String fileUrl;
    private UUID courseId;
}
