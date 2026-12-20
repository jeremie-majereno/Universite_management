package com.university.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
@DiscriminatorValue("STUDENT")
@PrimaryKeyJoinColumn(name = "user_id")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Student extends User {

    @Column(name = "student_number", unique = true)
    private String studentNumber;

    private String program;

    private Integer year;

    @ManyToMany(mappedBy = "students", fetch = FetchType.LAZY)
    private List<ClassGroup> enrolledClasses = new ArrayList<>();
}
