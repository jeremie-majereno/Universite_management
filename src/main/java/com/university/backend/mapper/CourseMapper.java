package com.university.backend.mapper;

import com.university.backend.dto.course.*;
import com.university.backend.entity.*;
import com.university.backend.exception.ResourceNotFoundException;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class CourseMapper {

    public CourseDTO toCourseDTO(Course c) {
        CourseDTO dto = new CourseDTO();
        dto.setId(c.getId());
        dto.setCode(c.getCode());
        dto.setName(c.getName());
        dto.setDescription(c.getDescription());
        dto.setSyllabus(c.getSyllabus());

        if (c.getProfessor() != null) {
            dto.setProfessorId(c.getProfessor().getId());
            dto.setProfessorName(c.getProfessor().getName());
        }
        dto.setBooks(c.getBooks().stream().map(this::toBookDTO).collect(Collectors.toList()));
        dto.setLabs(c.getLabs().stream().map(this::toLabDTO).collect(Collectors.toList()));
        dto.setVideos(c.getVideos().stream().map(this::toVideoDTO).collect(Collectors.toList()));
        return dto;
    }

    public ClassGroupDTO toClassGroupDTO(ClassGroup cg) {
        ClassGroupDTO dto = new ClassGroupDTO();
        dto.setId(cg.getId());
        dto.setName(cg.getName());
        dto.setCourseId(cg.getCourse().getId());
        dto.setCourseName(cg.getCourse().getName());
        dto.setCourseCode(cg.getCourse().getCode());
        if (cg.getCourse().getProfessor() != null) {
            dto.setProfessorId(cg.getCourse().getProfessor().getId());
            dto.setProfessorName(cg.getCourse().getProfessor().getName());
        }
        dto.setStudentIds(cg.getStudents().stream().map(Student::getId).collect(Collectors.toList()));
        return dto;
    }

    public BookDTO toBookDTO(Book b) {
        BookDTO dto = new BookDTO();
        dto.setId(b.getId());
        dto.setTitle(b.getTitle());
        dto.setAuthor(b.getAuthor());
        dto.setFileUrl(b.getFileUrl());
        dto.setCourseId(b.getCourse().getId());
        return dto;
    }

    public LabDTO toLabDTO(Lab l) {
        LabDTO dto = new LabDTO();
        dto.setId(l.getId());
        dto.setTitle(l.getTitle());
        dto.setDescription(l.getDescription());
        dto.setDueDate(l.getDueDate());
        dto.setFileUrl(l.getFileUrl());
        dto.setCourseId(l.getCourse().getId());
        return dto;
    }

    public VideoDTO toVideoDTO(Video v) {
        VideoDTO dto = new VideoDTO();
        dto.setId(v.getId());
        dto.setTitle(v.getTitle());
        dto.setUrl(v.getUrl());
        dto.setCourseId(v.getCourse().getId());
        return dto;
    }



}
