package com.university.backend.controller;

import com.university.backend.dto.grade.GradeDTO;
import com.university.backend.dto.grade.UpdateGradeRequest;
import com.university.backend.service.GradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<GradeDTO>> getGradesByCourse(@PathVariable UUID courseId) {
        return ResponseEntity.ok(gradeService.getGradesByCourse(courseId));
    }

    @GetMapping("/student/{studentId}/course/{courseId}")
    public ResponseEntity<GradeDTO> getGrade(@PathVariable UUID studentId, @PathVariable UUID courseId) {
        return ResponseEntity.ok(gradeService.getGrade(studentId, courseId));
    }

    @PutMapping("/student/{studentId}/course/{courseId}")
    @PreAuthorize("hasAnyRole('PROFESSOR', 'ADMIN')")
    public ResponseEntity<GradeDTO> upsertGrade(
            @PathVariable UUID studentId,
            @PathVariable UUID courseId,
            @Valid @RequestBody UpdateGradeRequest request) {
        return ResponseEntity.ok(gradeService.upsertGrade(studentId, courseId, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteGrade(@PathVariable UUID id) {
        gradeService.deleteGrade(id);
        return ResponseEntity.noContent().build();
    }
}
