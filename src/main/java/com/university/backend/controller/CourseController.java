package com.university.backend.controller;

import com.university.backend.dto.course.ClassGroupDTO;
import com.university.backend.dto.course.CourseDTO;
import com.university.backend.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<List<CourseDTO>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getCourse(@PathVariable UUID id) {
        return ResponseEntity.ok(courseService.getCourse(id));
    }

    @GetMapping("/{id}/classes")
    public ResponseEntity<List<ClassGroupDTO>> getCourseClasses(@PathVariable UUID id) {
        return ResponseEntity.ok(courseService.getClassGroupsByCourse(id));
    }
}
