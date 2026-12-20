package com.university.backend.controller;

import com.university.backend.dto.course.BookDTO;
import com.university.backend.dto.course.ClassGroupDTO;
import com.university.backend.dto.schedule.ScheduleSlotDTO;
import com.university.backend.dto.user.ProfessorDTO;
import com.university.backend.security.UserDetailsImpl;
import com.university.backend.service.CourseService;
import com.university.backend.service.ScheduleService;
import com.university.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/professors")
@RequiredArgsConstructor
public class ProfessorController {

    private final UserService userService;
    private final CourseService courseService;
    private final ScheduleService scheduleService;

    @GetMapping
    public ResponseEntity<List<ProfessorDTO>> getAllProfessors() {
        return ResponseEntity.ok(userService.getAllProfessors());
    }

    @GetMapping("/me")
    public ResponseEntity<ProfessorDTO> getMyProfile(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(userService.getProfessor(userDetails.getId()));
    }

    @GetMapping("/me/classes")
    public ResponseEntity<List<ClassGroupDTO>> getMyClasses(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(courseService.getClassGroupsByProfessor(userDetails.getId()));
    }

    @GetMapping("/me/schedule")
    public ResponseEntity<List<ScheduleSlotDTO>> getMySchedule(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(scheduleService.getSlotsByProfessor(userDetails.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorDTO> getProfessor(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.getProfessor(id));
    }

    @GetMapping("/{id}/classes")
    public ResponseEntity<List<ClassGroupDTO>> getProfessorClasses(@PathVariable UUID id) {
        return ResponseEntity.ok(courseService.getClassGroupsByProfessor(id));
    }

    @GetMapping("/{id}/schedule")
    public ResponseEntity<List<ScheduleSlotDTO>> getProfessorSchedule(@PathVariable UUID id) {
        return ResponseEntity.ok(scheduleService.getSlotsByProfessor(id));
    }

    // ─── Books ───────────────────────────────────────────────────────────────

    /** Add a book to one of the professor's courses. */
    @PostMapping("/me/courses/{courseId}/books")
    public ResponseEntity<BookDTO> addBook(
            @PathVariable UUID courseId,
            @RequestBody BookDTO request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return ResponseEntity.ok(courseService.addBookToCourse(courseId, userDetails.getId(), request));
    }

    /** Delete a book from one of the professor's courses. */
    @DeleteMapping("/me/courses/{courseId}/books/{bookId}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable UUID courseId,
            @PathVariable UUID bookId,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        courseService.deleteBookFromCourse(bookId, userDetails.getId());
        return ResponseEntity.noContent().build();
    }
}
