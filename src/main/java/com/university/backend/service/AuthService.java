package com.university.backend.service;

import com.university.backend.dto.auth.*;
import com.university.backend.entity.Admin;
import com.university.backend.entity.Professor;
import com.university.backend.entity.Student;
import com.university.backend.entity.User;
import com.university.backend.exception.BadRequestException;
import com.university.backend.mapper.AuthMapper;
import com.university.backend.repository.AdminRepository;
import com.university.backend.repository.ProfessorRepository;
import com.university.backend.repository.StudentRepository;
import com.university.backend.repository.UserRepository;
import com.university.backend.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authManager;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;
    private final AdminRepository adminRepository;
    private final AuthMapper mapper;

    public UserResponse login(LoginRequest request) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetailsImpl userDetails = (UserDetailsImpl) auth.getPrincipal();
        User user = userRepository.findByEmail(userDetails.getEmail()).orElseThrow();


        return mapper.toUserResponse(user);
    }



    @Transactional
    public UserResponse registerStudent(RegisterStudentRequest request) {
        validateEmailUnique(request.getEmail());
        if (studentRepository.existsByStudentNumber(request.getStudentNumber())) {
            throw new BadRequestException("Student number already exists");
        }
        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPassword(passwordEncoder.encode(request.getPassword()));
        student.setStudentNumber(request.getStudentNumber());
        student.setProgram(request.getProgram());
        student.setYear(request.getYear());
        studentRepository.save(student);
        return mapper.toUserResponse(student);
    }

    @Transactional
    public UserResponse registerProfessor(RegisterProfessorRequest request) {
        validateEmailUnique(request.getEmail());
        if (professorRepository.existsByStaffNumber(request.getStaffNumber())) {
            throw new BadRequestException("Staff number already exists");
        }
        Professor professor = new Professor();
        professor.setName(request.getName());
        professor.setEmail(request.getEmail());
        professor.setPassword(passwordEncoder.encode(request.getPassword()));
        professor.setStaffNumber(request.getStaffNumber());
        professor.setLanguages(request.getLanguages());
        professor.setYearsOfExperience(request.getYearsOfExperience());
        professor.setActive(true);
        professorRepository.save(professor);
        return mapper.toUserResponse(professor);
    }

    @Transactional
    public UserResponse registerAdmin(RegisterAdminRequest request) {
        validateEmailUnique(request.getEmail());
        if (adminRepository.existsByAdminNumber(request.getAdminNumber())) {
            throw new BadRequestException("Admin number already exists");
        }
        Admin admin = new Admin();
        admin.setName(request.getName());
        admin.setEmail(request.getEmail());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setAdminNumber(request.getAdminNumber());
        adminRepository.save(admin);
        return mapper.toUserResponse(admin);
    }

    private void validateEmailUnique(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new BadRequestException("Email already in use");
        }
    }


}
