package com.university.backend.dto.schedule;

import com.university.backend.entity.ScheduleSlot;
import lombok.Data;

import java.time.LocalTime;
import java.util.UUID;

@Data
public class ScheduleSlotDTO {
    private UUID id;
    private UUID classGroupId;
    private String classGroupName;
    private UUID courseId;
    private String courseCode;
    private String courseName;
    private UUID professorId;
    private String professorName;
    private ScheduleSlot.DayOfWeek day;
    private LocalTime startTime;
    private LocalTime endTime;
    private String room;
}
