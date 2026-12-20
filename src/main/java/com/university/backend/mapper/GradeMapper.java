package com.university.backend.mapper;

import com.university.backend.dto.grade.GradeDTO;
import com.university.backend.entity.Grade;
import org.springframework.stereotype.Component;

@Component
public class GradeMapper {

    public GradeDTO toGradeDTO(Grade g) {
        GradeDTO dto = new GradeDTO();
        dto.setId(g.getId());
        dto.setStudentId(g.getStudent().getId());
        dto.setStudentName(g.getStudent().getName());
        dto.setCourseId(g.getCourse().getId());
        dto.setCourseName(g.getCourse().getName());
        dto.setCourseCode(g.getCourse().getCode());
        dto.setCc(g.getCc());
        dto.setLab(g.getLab());
        dto.setExam(g.getExam());
        dto.setAverage(g.getAverage());
        return dto;
    }
}
