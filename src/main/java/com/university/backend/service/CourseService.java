package com.university.backend.service;

import com.university.backend.dto.course.*;
import com.university.backend.entity.*;
import com.university.backend.exception.BadRequestException;
import com.university.backend.exception.ResourceNotFoundException;
import com.university.backend.mapper.CourseMapper;
import com.university.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final ProfessorRepository professorRepository;
    private final StudentRepository studentRepository;
    private final ClassGroupRepository classGroupRepository;
    private final BookRepository bookRepository;
    private final CourseMapper mapper;

    // ─── Courses ─────────────────────────────────────────────

    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll().stream().map(mapper::toCourseDTO).collect(Collectors.toList());
    }

    public CourseDTO getCourse(UUID id) {
        return mapper.toCourseDTO(findCourse(id));
    }

    public List<CourseDTO> getCoursesByProfessor(UUID professorId) {
        return courseRepository.findByProfessorId(professorId)
                .stream().map(mapper::toCourseDTO).collect(Collectors.toList());
    }

    @Transactional
    public CourseDTO createCourse(CourseDTO request) {
        if (courseRepository.existsByCode(request.getCode())) {
            throw new BadRequestException("Course code already exists: " + request.getCode());
        }
        Course course = new Course();
        course.setCode(request.getCode());
        course.setName(request.getName());
        course.setDescription(request.getDescription());
        course.setSyllabus(request.getSyllabus());
        if (request.getProfessorId() != null) {
            Professor professor = professorRepository.findById(request.getProfessorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Professor", request.getProfessorId()));
            course.setProfessor(professor);
        }
        return mapper.toCourseDTO(courseRepository.save(course));
    }

    @Transactional
    public CourseDTO updateCourse(UUID id, CourseDTO request) {
        Course course = findCourse(id);
        if (request.getName() != null) course.setName(request.getName());
        if (request.getDescription() != null) course.setDescription(request.getDescription());
        if (request.getSyllabus() != null) course.setSyllabus(request.getSyllabus());
        if (request.getProfessorId() != null) {
            Professor professor = professorRepository.findById(request.getProfessorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Professor", request.getProfessorId()));
            course.setProfessor(professor);
        }
        return mapper.toCourseDTO(courseRepository.save(course));
    }

    @Transactional
    public void deleteCourse(UUID id) {
        if (!courseRepository.existsById(id)) throw new ResourceNotFoundException("Course", id);
        courseRepository.deleteById(id);
    }

    // ─── ClassGroups ─────────────────────────────────────────

    public List<ClassGroupDTO> getAllClassGroups() {
        return classGroupRepository.findAll().stream().map(mapper::toClassGroupDTO).collect(Collectors.toList());
    }

    public ClassGroupDTO getClassGroup(UUID id) {
        return mapper.toClassGroupDTO(findClassGroup(id));
    }

    public List<ClassGroupDTO> getClassGroupsByCourse(UUID courseId) {
        return classGroupRepository.findByCourseId(courseId)
                .stream().map(mapper::toClassGroupDTO).collect(Collectors.toList());
    }

    public List<ClassGroupDTO> getClassGroupsByProfessor(UUID professorId) {
        return classGroupRepository.findByProfessorId(professorId)
                .stream().map(mapper::toClassGroupDTO).collect(Collectors.toList());
    }

    public List<ClassGroupDTO> getClassGroupsByStudent(UUID studentId) {
        return classGroupRepository.findByStudentId(studentId)
                .stream().map(mapper::toClassGroupDTO).collect(Collectors.toList());
    }

    @Transactional
    public ClassGroupDTO createClassGroup(ClassGroupDTO request) {
        Course course = findCourse(request.getCourseId());
        ClassGroup classGroup = new ClassGroup();
        classGroup.setName(request.getName());
        classGroup.setCourse(course);
        return mapper.toClassGroupDTO(classGroupRepository.save(classGroup));
    }

    @Transactional
    public ClassGroupDTO enrollStudent(UUID classGroupId, UUID studentId) {
        ClassGroup classGroup = findClassGroup(classGroupId);
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", studentId));
        if (!classGroup.getStudents().contains(student)) {
            classGroup.getStudents().add(student);
            classGroupRepository.save(classGroup);
        }
        return mapper.toClassGroupDTO(classGroup);
    }

    @Transactional
    public ClassGroupDTO unenrollStudent(UUID classGroupId, UUID studentId) {
        ClassGroup classGroup = findClassGroup(classGroupId);
        classGroup.getStudents().removeIf(s -> s.getId().equals(studentId));
        return mapper.toClassGroupDTO(classGroupRepository.save(classGroup));
    }

    @Transactional
    public void deleteClassGroup(UUID id) {
        if (!classGroupRepository.existsById(id)) throw new ResourceNotFoundException("ClassGroup", id);
        classGroupRepository.deleteById(id);
    }

    // ─── Books ───────────────────────────────────────────────

    @Transactional
    public BookDTO addBookToCourse(UUID courseId, UUID professorId, BookDTO request) {
        Course course = findCourse(courseId);
        // Verify the professor owns this course
        if (course.getProfessor() == null || !course.getProfessor().getId().equals(professorId)) {
            throw new BadRequestException("You are not the professor of this course");
        }
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setFileUrl(request.getFileUrl());
        book.setCourse(course);
        return mapper.toBookDTO(bookRepository.save(book));
    }

    @Transactional
    public void deleteBookFromCourse(UUID bookId, UUID professorId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book", bookId));
        if (book.getCourse().getProfessor() == null
                || !book.getCourse().getProfessor().getId().equals(professorId)) {
            throw new BadRequestException("You are not the professor of this course");
        }
        bookRepository.deleteById(bookId);
    }



    private Course findCourse(UUID id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
    }

    private ClassGroup findClassGroup(UUID id) {
        return classGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ClassGroup", id));
    }
}
