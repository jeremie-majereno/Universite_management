package com.university.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "professors")
@DiscriminatorValue("PROFESSOR")
@PrimaryKeyJoinColumn(name = "user_id")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Professor extends User {

    @Column(name = "staff_number", unique = true)
    private String staffNumber;

    private String languages;

    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;

    private Boolean active = true;

    @OneToMany(mappedBy = "professor", fetch = FetchType.LAZY)
    private List<Course> courses = new ArrayList<>();

    @OneToMany(mappedBy = "professor", fetch = FetchType.LAZY)
    private List<ScheduleSlot> scheduleSlots = new ArrayList<>();
}
