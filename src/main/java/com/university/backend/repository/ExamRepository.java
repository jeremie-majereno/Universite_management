package com.university.backend.repository;

import com.university.backend.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExamRepository extends JpaRepository<Exam, UUID> {
    List<Exam> findByClassGroupId(UUID classGroupId);
    List<Exam> findByCourseId(UUID courseId);

    @Query("""
        SELECT e FROM Exam e
        JOIN e.classGroup cg
        JOIN cg.students s
        WHERE s.id = :studentId
        ORDER BY e.date ASC
    """)
    List<Exam> findByStudentId(UUID studentId);
}
