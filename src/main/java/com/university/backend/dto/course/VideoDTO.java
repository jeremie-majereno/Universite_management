package com.university.backend.dto.course;

import lombok.Data;

import java.util.UUID;

@Data
public class VideoDTO {
    private UUID id;
    private String title;
    private String url;
    private UUID courseId;
}
