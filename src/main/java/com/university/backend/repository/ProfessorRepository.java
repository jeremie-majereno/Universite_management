package com.university.backend.repository;

import com.university.backend.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, UUID> {
    Optional<Professor> findByEmail(String email);
    Optional<Professor> findByStaffNumber(String staffNumber);
    boolean existsByStaffNumber(String staffNumber);
    List<Professor> findByActive(Boolean active);
}
