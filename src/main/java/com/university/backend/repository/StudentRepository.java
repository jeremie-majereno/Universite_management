package com.university.backend.repository;

import com.university.backend.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {
    Optional<Student> findByEmail(String email);
    Optional<Student> findByStudentNumber(String studentNumber);
    boolean existsByStudentNumber(String studentNumber);

    @Query("SELECT s FROM Student s JOIN s.enrolledClasses c WHERE c.id = :classGroupId")
    List<Student> findByEnrolledClassGroupId(UUID classGroupId);
}
