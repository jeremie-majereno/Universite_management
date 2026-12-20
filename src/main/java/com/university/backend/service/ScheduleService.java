package com.university.backend.service;

import com.university.backend.dto.schedule.ExamDTO;
import com.university.backend.dto.schedule.ScheduleSlotDTO;
import com.university.backend.entity.*;
import com.university.backend.exception.ResourceNotFoundException;
import com.university.backend.mapper.ScheduleMapper;
import com.university.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleSlotRepository slotRepository;
    private final ExamRepository examRepository;
    private final ClassGroupRepository classGroupRepository;
    private final CourseRepository courseRepository;
    private final ProfessorRepository professorRepository;
    private final ScheduleMapper mapper;

    // ─── Schedule Slots ──────────────────────────────────────

    public List<ScheduleSlotDTO> getSlotsByStudent(UUID studentId) {
        return slotRepository.findByStudentId(studentId).stream()
                .map(mapper::toSlotDTO).collect(Collectors.toList());
    }

    public List<ScheduleSlotDTO> getSlotsByProfessor(UUID professorId) {
        return slotRepository.findByProfessorId(professorId).stream()
                .map(mapper::toSlotDTO).collect(Collectors.toList());
    }

    public List<ScheduleSlotDTO> getSlotsByClassGroup(UUID classGroupId) {
        return slotRepository.findByClassGroupId(classGroupId).stream()
                .map(mapper::toSlotDTO).collect(Collectors.toList());
    }

    public List<ScheduleSlotDTO> getAllSlots() {
        return slotRepository.findAll().stream().map(mapper::toSlotDTO).collect(Collectors.toList());
    }

    @Transactional
    public ScheduleSlotDTO createSlot(ScheduleSlotDTO request) {
        ScheduleSlot slot = new ScheduleSlot();
        slot.setClassGroup(findClassGroup(request.getClassGroupId()));
        slot.setCourse(findCourse(request.getCourseId()));
        slot.setProfessor(findProfessor(request.getProfessorId()));
        slot.setDay(request.getDay());
        slot.setStartTime(request.getStartTime());
        slot.setEndTime(request.getEndTime());
        slot.setRoom(request.getRoom());
        return mapper.toSlotDTO(slotRepository.save(slot));
    }

    @Transactional
    public ScheduleSlotDTO updateSlot(UUID id, ScheduleSlotDTO request) {
        ScheduleSlot slot = slotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ScheduleSlot", id));
        if (request.getDay() != null) slot.setDay(request.getDay());
        if (request.getStartTime() != null) slot.setStartTime(request.getStartTime());
        if (request.getEndTime() != null) slot.setEndTime(request.getEndTime());
        if (request.getRoom() != null) slot.setRoom(request.getRoom());
        return mapper.toSlotDTO(slotRepository.save(slot));
    }

    @Transactional
    public void deleteSlot(UUID id) {
        if (!slotRepository.existsById(id)) throw new ResourceNotFoundException("ScheduleSlot", id);
        slotRepository.deleteById(id);
    }

    // ─── Exams ───────────────────────────────────────────────

    public List<ExamDTO> getExamsByStudent(UUID studentId) {
        return examRepository.findByStudentId(studentId).stream()
                .map(mapper::toExamDTO).collect(Collectors.toList());
    }

    public List<ExamDTO> getExamsByClassGroup(UUID classGroupId) {
        return examRepository.findByClassGroupId(classGroupId).stream()
                .map(mapper::toExamDTO).collect(Collectors.toList());
    }

    public List<ExamDTO> getAllExams() {
        return examRepository.findAll().stream().map(mapper::toExamDTO).collect(Collectors.toList());
    }

    @Transactional
    public ExamDTO createExam(ExamDTO request) {
        Exam exam = new Exam();
        exam.setCourse(findCourse(request.getCourseId()));
        exam.setClassGroup(findClassGroup(request.getClassGroupId()));
        exam.setDate(request.getDate());
        exam.setTime(request.getTime());
        exam.setRoom(request.getRoom());
        exam.setSubject(request.getSubject());
        return mapper.toExamDTO(examRepository.save(exam));
    }

    @Transactional
    public void deleteExam(UUID id) {
        if (!examRepository.existsById(id)) throw new ResourceNotFoundException("Exam", id);
        examRepository.deleteById(id);
    }


    private ClassGroup findClassGroup(UUID id) {
        return classGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ClassGroup", id));
    }

    private Course findCourse(UUID id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
    }

    private Professor findProfessor(UUID id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor", id));
    }
}
