package com.university.backend.mapper;

import com.university.backend.dto.schedule.ExamDTO;
import com.university.backend.dto.schedule.ScheduleSlotDTO;
import com.university.backend.entity.*;
import com.university.backend.exception.ResourceNotFoundException;
import com.university.backend.repository.ClassGroupRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ScheduleMapper {

    public ScheduleSlotDTO toSlotDTO(ScheduleSlot s) {
        ScheduleSlotDTO dto = new ScheduleSlotDTO();
        dto.setId(s.getId());
        dto.setClassGroupId(s.getClassGroup().getId());
        dto.setClassGroupName(s.getClassGroup().getName());
        dto.setCourseId(s.getCourse().getId());
        dto.setCourseCode(s.getCourse().getCode());
        dto.setCourseName(s.getCourse().getName());
        dto.setProfessorId(s.getProfessor().getId());
        dto.setProfessorName(s.getProfessor().getName());
        dto.setDay(s.getDay());
        dto.setStartTime(s.getStartTime());
        dto.setEndTime(s.getEndTime());
        dto.setRoom(s.getRoom());
        return dto;
    }

    public ExamDTO toExamDTO(Exam e) {
        ExamDTO dto = new ExamDTO();
        dto.setId(e.getId());
        dto.setCourseId(e.getCourse().getId());
        dto.setCourseCode(e.getCourse().getCode());
        dto.setCourseName(e.getCourse().getName());
        dto.setClassGroupId(e.getClassGroup().getId());
        dto.setClassGroupName(e.getClassGroup().getName());
        dto.setDate(e.getDate());
        dto.setTime(e.getTime());
        dto.setRoom(e.getRoom());
        dto.setSubject(e.getSubject());
        return dto;
    }


}
