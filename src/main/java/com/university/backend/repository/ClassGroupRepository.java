package com.university.backend.repository;

import com.university.backend.entity.ClassGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ClassGroupRepository extends JpaRepository<ClassGroup, UUID> {
    List<ClassGroup> findByCourseId(UUID courseId);

    @Query("SELECT cg FROM ClassGroup cg JOIN cg.students s WHERE s.id = :studentId")
    List<ClassGroup> findByStudentId(UUID studentId);

    @Query("SELECT cg FROM ClassGroup cg WHERE cg.course.professor.id = :professorId")
    List<ClassGroup> findByProfessorId(UUID professorId);
}
