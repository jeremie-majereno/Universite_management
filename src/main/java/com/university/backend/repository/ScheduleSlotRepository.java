package com.university.backend.repository;

import com.university.backend.entity.ScheduleSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ScheduleSlotRepository extends JpaRepository<ScheduleSlot, UUID> {
    List<ScheduleSlot> findByClassGroupId(UUID classGroupId);
    List<ScheduleSlot> findByProfessorId(UUID professorId);

    @Query("""
        SELECT ss FROM ScheduleSlot ss
        JOIN ss.classGroup cg
        JOIN cg.students s
        WHERE s.id = :studentId
    """)
    List<ScheduleSlot> findByStudentId(UUID studentId);
}
