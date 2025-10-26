package com.ridingschool.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "riders")
public class Rider {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", length = 200, nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(name = "level", length = 20, nullable = false)
    private RiderLevel level;

    @Column(name = "credits", nullable = false)
    private int credits;

    @Column(name = "created_at")
    private Instant createdAt;

    @OneToMany(mappedBy = "rider", fetch = FetchType.LAZY)
    private List<Booking> bookings = new ArrayList<>();

    @OneToOne(mappedBy = "rider", fetch = FetchType.LAZY)
    private CreditAccount creditAccount;

    public Rider() {}

    public Rider(String fullName, RiderLevel level) {
        this.fullName = fullName;
        this.level = level;
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public RiderLevel getLevel() { return level; }
    public void setLevel(RiderLevel level) { this.level = level; }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public List<Booking> getBookings() { return bookings; }
    public CreditAccount getCreditAccount() { return creditAccount; }
}