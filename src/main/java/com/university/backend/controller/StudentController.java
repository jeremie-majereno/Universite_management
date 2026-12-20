package com.university.backend.controller;

import com.university.backend.dto.course.ClassGroupDTO;
import com.university.backend.dto.grade.GradeDTO;
import com.university.backend.dto.schedule.ExamDTO;
import com.university.backend.dto.schedule.ScheduleSlotDTO;
import com.university.backend.dto.user.StudentDTO;
import com.university.backend.security.UserDetailsImpl;
import com.university.backend.service.CourseService;
import com.university.backend.service.GradeService;
import com.university.backend.service.ScheduleService;
import com.university.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final UserService userService;
    private final GradeService gradeService;
    private final ScheduleService scheduleService;
    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        return ResponseEntity.ok(userService.getAllStudents());
    }

    @GetMapping("/me")
    public ResponseEntity<StudentDTO> getMyProfile(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(userService.getStudent(userDetails.getId()));
    }

    @GetMapping("/me/grades")
    public ResponseEntity<List<GradeDTO>> getMyGrades(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(gradeService.getGradesByStudent(userDetails.getId()));
    }

    @GetMapping("/me/schedule")
    public ResponseEntity<List<ScheduleSlotDTO>> getMySchedule(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(scheduleService.getSlotsByStudent(userDetails.getId()));
    }

    @GetMapping("/me/exams")
    public ResponseEntity<List<ExamDTO>> getMyExams(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(scheduleService.getExamsByStudent(userDetails.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudent(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.getStudent(id));
    }

    @GetMapping("/me/classes")
    public ResponseEntity<List<ClassGroupDTO>> getMyClasses(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(courseService.getClassGroupsByStudent(userDetails.getId()));
    }

    @GetMapping("/{id}/grades")
    public ResponseEntity<List<GradeDTO>> getStudentGrades(@PathVariable UUID id) {
        return ResponseEntity.ok(gradeService.getGradesByStudent(id));
    }
}
