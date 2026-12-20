package com.university.backend.service;

import com.university.backend.dto.auth.LoginRequest;
import com.university.backend.dto.auth.RegisterStudentRequest;
import com.university.backend.dto.auth.UserResponse;
import com.university.backend.entity.Student;
import com.university.backend.exception.BadRequestException;
import com.university.backend.repository.AdminRepository;
import com.university.backend.repository.ProfessorRepository;
import com.university.backend.repository.StudentRepository;
import com.university.backend.repository.UserRepository;
import com.university.backend.security.UserDetailsImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock private AuthenticationManager authManager;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private UserRepository userRepository;
    @Mock private StudentRepository studentRepository;
    @Mock private ProfessorRepository professorRepository;
    @Mock private AdminRepository adminRepository;

    @InjectMocks
    private AuthService authService;

    private Student mockStudent;

    @BeforeEach
    void setUp() {
        mockStudent = new Student();
        ReflectionTestUtils.setField(mockStudent, "id", UUID.randomUUID());
        mockStudent.setName("Alice");
        mockStudent.setEmail("alice@uni.com");
        mockStudent.setPassword("encodedPwd");
        mockStudent.setStudentNumber("STU001");
    }

    // ─── Login ────────────────────────────────────────────────

    @Test
    void login_withValidCredentials_shouldReturnUserResponse() {
        UserDetailsImpl userDetails = new UserDetailsImpl(mockStudent);
        Authentication auth = new UsernamePasswordAuthenticationToken(userDetails, null, List.of());
        when(authManager.authenticate(any())).thenReturn(auth);
        when(userRepository.findByEmail("alice@uni.com")).thenReturn(Optional.of(mockStudent));

        UserResponse result = authService.login(new LoginRequest() {{
            setEmail("alice@uni.com");
            setPassword("Password1");
        }});

        assertThat(result.getEmail()).isEqualTo("alice@uni.com");
        assertThat(result.getName()).isEqualTo("Alice");
    }

    @Test
    void login_withBadCredentials_shouldThrow() {
        when(authManager.authenticate(any())).thenThrow(new BadCredentialsException("bad"));

        assertThatThrownBy(() -> authService.login(new LoginRequest() {{
            setEmail("wrong@uni.com");
            setPassword("wrong");
        }})).isInstanceOf(BadCredentialsException.class);
    }

    // ─── Register Student ─────────────────────────────────────

    @Test
    void registerStudent_withValidData_shouldSaveAndReturn() {
        when(userRepository.existsByEmail(any())).thenReturn(false);
        when(studentRepository.existsByStudentNumber(any())).thenReturn(false);
        when(passwordEncoder.encode(any())).thenReturn("encoded");
        when(studentRepository.save(any())).thenAnswer(inv -> {
            Student s = inv.getArgument(0);
            ReflectionTestUtils.setField(s, "id", UUID.randomUUID());
            return s;
        });

        RegisterStudentRequest req = new RegisterStudentRequest();
        req.setName("Bob");
        req.setEmail("bob@uni.com");
        req.setPassword("Password1");
        req.setStudentNumber("STU002");
        req.setProgram("CS");
        req.setYear(2);

        UserResponse result = authService.registerStudent(req);

        assertThat(result.getEmail()).isEqualTo("bob@uni.com");
        verify(studentRepository).save(any());
    }

    @Test
    void registerStudent_withDuplicateEmail_shouldThrowBadRequest() {
        when(userRepository.existsByEmail("duplicate@uni.com")).thenReturn(true);

        RegisterStudentRequest req = new RegisterStudentRequest();
        req.setName("Bob");
        req.setEmail("duplicate@uni.com");
        req.setPassword("Password1");
        req.setStudentNumber("STU003");
        req.setProgram("CS");
        req.setYear(1);

        assertThatThrownBy(() -> authService.registerStudent(req))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("Email already in use");
    }

    @Test
    void registerStudent_withDuplicateStudentNumber_shouldThrowBadRequest() {
        when(userRepository.existsByEmail(any())).thenReturn(false);
        when(studentRepository.existsByStudentNumber("STU001")).thenReturn(true);

        RegisterStudentRequest req = new RegisterStudentRequest();
        req.setName("Charlie");
        req.setEmail("charlie@uni.com");
        req.setPassword("Password1");
        req.setStudentNumber("STU001");
        req.setProgram("Math");
        req.setYear(3);

        assertThatThrownBy(() -> authService.registerStudent(req))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("Student number");
    }
}
