package com.university.backend.controller;

import com.university.backend.dto.course.ClassGroupDTO;
import com.university.backend.dto.course.CourseDTO;
import com.university.backend.dto.schedule.ExamDTO;
import com.university.backend.dto.schedule.ScheduleSlotDTO;
import com.university.backend.dto.user.AdminDTO;
import com.university.backend.dto.user.ProfessorDTO;
import com.university.backend.dto.user.StudentDTO;
import com.university.backend.security.UserDetailsImpl;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.university.backend.service.CourseService;
import com.university.backend.service.ScheduleService;
import com.university.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final CourseService courseService;
    private final ScheduleService scheduleService;

    // ─── Admins ──────────────────────────────────────────────

    @GetMapping("/me")
    public ResponseEntity<AdminDTO> getMyProfile(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(userService.getAdminByEmail(userDetails.getEmail()));
    }

    @GetMapping("/admins")
    public ResponseEntity<List<AdminDTO>> getAllAdmins() {
        return ResponseEntity.ok(userService.getAllAdmins());
    }

    @PostMapping("/admins")
    public ResponseEntity<AdminDTO> createAdmin(@RequestBody AdminDTO request) {
        return ResponseEntity.ok(userService.createAdmin(request));
    }

    @DeleteMapping("/admins/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable UUID id) {
        userService.deleteAdmin(id);
        return ResponseEntity.noContent().build();
    }

    // ─── Students ────────────────────────────────────────────

    @GetMapping("/students")
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        return ResponseEntity.ok(userService.getAllStudents());
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<StudentDTO> getStudent(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.getStudent(id));
    }

    @PostMapping("/students")
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO request) {
        return ResponseEntity.ok(userService.createStudent(request));
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable UUID id, @RequestBody StudentDTO request) {
        return ResponseEntity.ok(userService.updateStudent(id, request));
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable UUID id) {
        userService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // ─── Professors ──────────────────────────────────────────

    @GetMapping("/professors")
    public ResponseEntity<List<ProfessorDTO>> getAllProfessors() {
        return ResponseEntity.ok(userService.getAllProfessors());
    }

    @GetMapping("/professors/{id}")
    public ResponseEntity<ProfessorDTO> getProfessor(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.getProfessor(id));
    }

    @PostMapping("/professors")
    public ResponseEntity<ProfessorDTO> createProfessor(@RequestBody ProfessorDTO request) {
        return ResponseEntity.ok(userService.createProfessor(request));
    }

    @PutMapping("/professors/{id}")
    public ResponseEntity<ProfessorDTO> updateProfessor(@PathVariable UUID id, @RequestBody ProfessorDTO request) {
        return ResponseEntity.ok(userService.updateProfessor(id, request));
    }

    @DeleteMapping("/professors/{id}")
    public ResponseEntity<Void> deleteProfessor(@PathVariable UUID id) {
        userService.deleteProfessor(id);
        return ResponseEntity.noContent().build();
    }

    // ─── Courses ─────────────────────────────────────────────

    @GetMapping("/courses")
    public ResponseEntity<List<CourseDTO>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PostMapping("/courses")
    public ResponseEntity<CourseDTO> createCourse(@RequestBody CourseDTO request) {
        return ResponseEntity.ok(courseService.createCourse(request));
    }

    @PutMapping("/courses/{id}")
    public ResponseEntity<CourseDTO> updateCourse(@PathVariable UUID id, @RequestBody CourseDTO request) {
        return ResponseEntity.ok(courseService.updateCourse(id, request));
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable UUID id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    // ─── Classes ─────────────────────────────────────────────

    @GetMapping("/classes")
    public ResponseEntity<List<ClassGroupDTO>> getAllClasses() {
        return ResponseEntity.ok(courseService.getAllClassGroups());
    }

    @PostMapping("/classes")
    public ResponseEntity<ClassGroupDTO> createClass(@RequestBody ClassGroupDTO request) {
        return ResponseEntity.ok(courseService.createClassGroup(request));
    }

    @DeleteMapping("/classes/{id}")
    public ResponseEntity<Void> deleteClass(@PathVariable UUID id) {
        courseService.deleteClassGroup(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/classes/{classId}/students/{studentId}")
    public ResponseEntity<ClassGroupDTO> enrollStudent(@PathVariable UUID classId, @PathVariable UUID studentId) {
        return ResponseEntity.ok(courseService.enrollStudent(classId, studentId));
    }

    @DeleteMapping("/classes/{classId}/students/{studentId}")
    public ResponseEntity<ClassGroupDTO> unenrollStudent(@PathVariable UUID classId, @PathVariable UUID studentId) {
        return ResponseEntity.ok(courseService.unenrollStudent(classId, studentId));
    }

    // ─── Schedule ────────────────────────────────────────────

    @GetMapping("/schedule")
    public ResponseEntity<List<ScheduleSlotDTO>> getAllSlots() {
        return ResponseEntity.ok(scheduleService.getAllSlots());
    }

    @PostMapping("/schedule")
    public ResponseEntity<ScheduleSlotDTO> createSlot(@RequestBody ScheduleSlotDTO request) {
        return ResponseEntity.ok(scheduleService.createSlot(request));
    }

    @PutMapping("/schedule/{id}")
    public ResponseEntity<ScheduleSlotDTO> updateSlot(@PathVariable UUID id, @RequestBody ScheduleSlotDTO request) {
        return ResponseEntity.ok(scheduleService.updateSlot(id, request));
    }

    @DeleteMapping("/schedule/{id}")
    public ResponseEntity<Void> deleteSlot(@PathVariable UUID id) {
        scheduleService.deleteSlot(id);
        return ResponseEntity.noContent().build();
    }

    // ─── Exams ───────────────────────────────────────────────

    @GetMapping("/exams")
    public ResponseEntity<List<ExamDTO>> getAllExams() {
        return ResponseEntity.ok(scheduleService.getAllExams());
    }

    @PostMapping("/exams")
    public ResponseEntity<ExamDTO> createExam(@RequestBody ExamDTO request) {
        return ResponseEntity.ok(scheduleService.createExam(request));
    }

    @DeleteMapping("/exams/{id}")
    public ResponseEntity<Void> deleteExam(@PathVariable UUID id) {
        scheduleService.deleteExam(id);
        return ResponseEntity.noContent().build();
    }
}
