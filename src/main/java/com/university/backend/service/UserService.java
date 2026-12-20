package com.university.backend.service;

import com.university.backend.dto.user.*;
import com.university.backend.entity.*;
import com.university.backend.exception.BadRequestException;
import com.university.backend.exception.ResourceNotFoundException;
import com.university.backend.mapper.UserMapper;
import com.university.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final ProfessorRepository professorRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper mapper;

    // ─── Students ────────────────────────────────────────────

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream().map(mapper::toStudentDTO).collect(Collectors.toList());
    }

    public StudentDTO getStudent(UUID id) {
        return mapper.toStudentDTO(findStudent(id));
    }

    @Transactional
    public StudentDTO createStudent(StudentDTO request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already in use");
        }
        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPassword(passwordEncoder.encode(
                request.getPassword() != null ? request.getPassword() : "changement"
        ));
        student.setStudentNumber(request.getStudentNumber());
        student.setProgram(request.getProgram());
        student.setYear(request.getYear());
        return mapper.toStudentDTO(studentRepository.save(student));
    }

    @Transactional
    public StudentDTO updateStudent(UUID id, StudentDTO request) {
        Student student = findStudent(id);
        if (request.getName() != null) student.setName(request.getName());
        if (request.getProgram() != null) student.setProgram(request.getProgram());
        if (request.getYear() != null) student.setYear(request.getYear());
        return mapper.toStudentDTO(studentRepository.save(student));
    }

    @Transactional
    public void deleteStudent(UUID id) {
        if (!studentRepository.existsById(id)) throw new ResourceNotFoundException("Student", id);
        studentRepository.deleteById(id);
    }

    // ─── Professors ──────────────────────────────────────────

    public List<ProfessorDTO> getAllProfessors() {
        return professorRepository.findAll().stream().map(mapper::toProfessorDTO).collect(Collectors.toList());
    }

    public ProfessorDTO getProfessor(UUID id) {
        return mapper.toProfessorDTO(findProfessor(id));
    }

    @Transactional
    public ProfessorDTO createProfessor(ProfessorDTO request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already in use");
        }
        Professor professor = new Professor();
        professor.setName(request.getName());
        professor.setEmail(request.getEmail());
        professor.setPassword(passwordEncoder.encode(
                request.getPassword() != null ? request.getPassword() : "changement"
        ));
        professor.setStaffNumber(request.getStaffNumber());
        professor.setLanguages(request.getLanguages());
        professor.setYearsOfExperience(request.getYearsOfExperience());
        professor.setActive(request.getActive() != null ? request.getActive() : true);
        return mapper.toProfessorDTO(professorRepository.save(professor));
    }

    @Transactional
    public ProfessorDTO updateProfessor(UUID id, ProfessorDTO request) {
        Professor professor = findProfessor(id);
        if (request.getName() != null) professor.setName(request.getName());
        if (request.getLanguages() != null) professor.setLanguages(request.getLanguages());
        if (request.getYearsOfExperience() != null) professor.setYearsOfExperience(request.getYearsOfExperience());
        if (request.getActive() != null) professor.setActive(request.getActive());
        return mapper.toProfessorDTO(professorRepository.save(professor));
    }

    @Transactional
    public void deleteProfessor(UUID id) {
        if (!professorRepository.existsById(id)) throw new ResourceNotFoundException("Professor", id);
        professorRepository.deleteById(id);
    }

    // ─── Admins ───────────────────────────────────────────────

    public List<AdminDTO> getAllAdmins() {
        return adminRepository.findAll().stream().map(mapper::toAdminDTO).collect(Collectors.toList());
    }

    public AdminDTO getAdminByEmail(String email) {
        return adminRepository.findByEmail(email)
                .map(mapper::toAdminDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Admin", email));
    }

    @Transactional
    public AdminDTO createAdmin(AdminDTO request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already in use");
        }
        Admin admin = new Admin();
        admin.setName(request.getName());
        admin.setEmail(request.getEmail());
        admin.setPassword(passwordEncoder.encode(
                request.getPassword() != null ? request.getPassword() : "changeme"
        ));
        admin.setAdminNumber(request.getAdminNumber());
        return mapper.toAdminDTO(adminRepository.save(admin));
    }

    @Transactional
    public void deleteAdmin(UUID id) {
        if (!adminRepository.existsById(id)) throw new ResourceNotFoundException("Admin", id);
        adminRepository.deleteById(id);
    }

    // ─── Profile ─────────────────────────────────────────────

    @Transactional
    public void updateProfile(String email, UpdateProfileRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", email));
        if (request.getName() != null) user.setName(request.getName());
        if (request.getAvatar() != null) user.setAvatar(request.getAvatar());
        if (request.getNewPassword() != null) {
            if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
                throw new BadRequestException("Current password is incorrect");
            }
            user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        }
        // Professor-specific fields
        if (user instanceof Professor professor) {
            if (request.getLanguages() != null) professor.setLanguages(request.getLanguages());
            if (request.getYearsOfExperience() != null) professor.setYearsOfExperience(request.getYearsOfExperience());
        }
        userRepository.save(user);
    }


    private Student findStudent(UUID id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }

    private Professor findProfessor(UUID id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor", id));
    }
}
