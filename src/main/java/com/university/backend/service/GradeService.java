package com.university.backend.service;

import com.university.backend.dto.grade.GradeDTO;
import com.university.backend.dto.grade.UpdateGradeRequest;
import com.university.backend.entity.Course;
import com.university.backend.entity.Grade;
import com.university.backend.entity.Student;
import com.university.backend.exception.ResourceNotFoundException;
import com.university.backend.mapper.GradeMapper;
import com.university.backend.repository.CourseRepository;
import com.university.backend.repository.GradeRepository;
import com.university.backend.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GradeService {

    private final GradeRepository gradeRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final GradeMapper mapper;

    public List<GradeDTO> getGradesByStudent(UUID studentId) {
        return gradeRepository.findByStudentId(studentId)
                .stream().map(mapper::toGradeDTO).collect(Collectors.toList());
    }

    public List<GradeDTO> getGradesByCourse(UUID courseId) {
        return gradeRepository.findByCourseId(courseId)
                .stream().map(mapper::toGradeDTO).collect(Collectors.toList());
    }

    public GradeDTO getGrade(UUID studentId, UUID courseId) {
        Grade grade = gradeRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Grade not found for student " + studentId + " and course " + courseId));
        return mapper.toGradeDTO(grade);
    }

    @Transactional
    public GradeDTO upsertGrade(UUID studentId, UUID courseId, UpdateGradeRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));

        Grade grade = gradeRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseGet(() -> {
                    Grade g = new Grade();
                    g.setStudent(student);
                    g.setCourse(course);
                    return g;
                });

        if (request.getCc() != null) grade.setCc(request.getCc());
        if (request.getLab() != null) grade.setLab(request.getLab());
        if (request.getExam() != null) grade.setExam(request.getExam());

        return mapper.toGradeDTO(gradeRepository.save(grade));
    }

    @Transactional
    public void deleteGrade(UUID id) {
        if (!gradeRepository.existsById(id)) throw new ResourceNotFoundException("Grade", id);
        gradeRepository.deleteById(id);
    }


}
