package com.ridingschool.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "instructors")
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", length = 200, nullable = false)
    private String fullName;

    @Column(name = "specialization", length = 100)
    private String specialization;

    @Column(name = "created_at")
    private Instant createdAt;

    @OneToMany(mappedBy = "instructor", fetch = FetchType.LAZY)
    private List<Lesson> lessons = new ArrayList<>();

    public Instructor() {}

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public List<Lesson> getLessons() { return lessons; }
}