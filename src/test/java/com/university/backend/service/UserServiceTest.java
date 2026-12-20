package com.university.backend.service;

import com.university.backend.dto.user.StudentDTO;
import com.university.backend.entity.Student;
import com.university.backend.exception.BadRequestException;
import com.university.backend.exception.ResourceNotFoundException;
import com.university.backend.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private StudentRepository studentRepository;
    @Mock private ProfessorRepository professorRepository;
    @Mock private AdminRepository adminRepository;
    @Mock private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private UUID studentId;
    private Student student;

    @BeforeEach
    void setUp() {
        studentId = UUID.randomUUID();
        student = new Student();
        ReflectionTestUtils.setField(student, "id", studentId);
        student.setName("Alice");
        student.setEmail("alice@uni.com");
        student.setStudentNumber("STU001");
        student.setProgram("CS");
        student.setYear(2);
        student.setEnrolledClasses(new ArrayList<>());
    }

    // ─── getStudent ───────────────────────────────────────────

    @Test
    void getStudent_withValidId_shouldReturnDTO() {
        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));

        StudentDTO result = userService.getStudent(studentId);

        assertThat(result.getEmail()).isEqualTo("alice@uni.com");
        assertThat(result.getName()).isEqualTo("Alice");
    }

    @Test
    void getStudent_withUnknownId_shouldThrowNotFound() {
        when(studentRepository.findById(any())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.getStudent(UUID.randomUUID()))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ─── createStudent ────────────────────────────────────────

    @Test
    void createStudent_withNewEmail_shouldSaveAndReturn() {
        when(userRepository.existsByEmail("new@uni.com")).thenReturn(false);
        when(passwordEncoder.encode(any())).thenReturn("hashed");
        when(studentRepository.save(any())).thenAnswer(inv -> {
            Student s = inv.getArgument(0);
            ReflectionTestUtils.setField(s, "id", UUID.randomUUID());
            s.setEnrolledClasses(new ArrayList<>());
            return s;
        });

        StudentDTO req = new StudentDTO();
        req.setName("Bob");
        req.setEmail("new@uni.com");
        req.setPassword("Password1");
        req.setStudentNumber("STU099");
        req.setProgram("Math");
        req.setYear(1);

        StudentDTO result = userService.createStudent(req);

        assertThat(result.getEmail()).isEqualTo("new@uni.com");
        verify(studentRepository).save(any());
    }

    @Test
    void createStudent_withDuplicateEmail_shouldThrow() {
        when(userRepository.existsByEmail("dup@uni.com")).thenReturn(true);

        StudentDTO req = new StudentDTO();
        req.setEmail("dup@uni.com");

        assertThatThrownBy(() -> userService.createStudent(req))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("Email already in use");
    }

    // ─── updateStudent ────────────────────────────────────────

    @Test
    void updateStudent_shouldUpdateFields() {
        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));
        when(studentRepository.save(any())).thenReturn(student);

        StudentDTO update = new StudentDTO();
        update.setName("Alice Updated");
        update.setProgram("Physics");

        StudentDTO result = userService.updateStudent(studentId, update);

        assertThat(result.getName()).isEqualTo("Alice Updated");
        assertThat(result.getProgram()).isEqualTo("Physics");
    }

    // ─── deleteStudent ────────────────────────────────────────

    @Test
    void deleteStudent_withValidId_shouldDelete() {
        when(studentRepository.existsById(studentId)).thenReturn(true);

        userService.deleteStudent(studentId);

        verify(studentRepository).deleteById(studentId);
    }

    @Test
    void deleteStudent_withUnknownId_shouldThrow() {
        when(studentRepository.existsById(any())).thenReturn(false);

        assertThatThrownBy(() -> userService.deleteStudent(UUID.randomUUID()))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
