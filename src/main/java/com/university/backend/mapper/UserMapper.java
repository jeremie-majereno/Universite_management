package com.university.backend.mapper;


import com.university.backend.dto.user.AdminDTO;
import com.university.backend.dto.user.ProfessorDTO;
import com.university.backend.dto.user.StudentDTO;
import com.university.backend.entity.Admin;
import com.university.backend.entity.Course;
import com.university.backend.entity.Professor;
import com.university.backend.entity.Student;
import com.university.backend.exception.ResourceNotFoundException;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class UserMapper {


    public StudentDTO toStudentDTO(Student s) {
        StudentDTO dto = new StudentDTO();
        dto.setId(s.getId());
        dto.setName(s.getName());
        dto.setEmail(s.getEmail());
        dto.setStudentNumber(s.getStudentNumber());
        dto.setProgram(s.getProgram());
        dto.setYear(s.getYear());
        dto.setAvatar(s.getAvatar());
        dto.setEnrolledClassIds(s.getEnrolledClasses().stream()
                .map(cg -> cg.getId()).collect(Collectors.toList()));
        return dto;
    }

    public ProfessorDTO toProfessorDTO(Professor p) {
        ProfessorDTO dto = new ProfessorDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setEmail(p.getEmail());
        dto.setStaffNumber(p.getStaffNumber());
        dto.setLanguages(p.getLanguages());
        dto.setYearsOfExperience(p.getYearsOfExperience());
        dto.setActive(p.getActive());
        dto.setAvatar(p.getAvatar());
        dto.setCourseIds(p.getCourses().stream().map(Course::getId).collect(Collectors.toList()));
        return dto;
    }

    public AdminDTO toAdminDTO(Admin a) {
        AdminDTO dto = new AdminDTO();
        dto.setId(a.getId());
        dto.setName(a.getName());
        dto.setEmail(a.getEmail());
        dto.setAdminNumber(a.getAdminNumber());
        dto.setAvatar(a.getAvatar());
        return dto;
    }

}
