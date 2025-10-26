package com.ridingschool.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "credit_accounts")
public class CreditAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rider_id", nullable = false, unique = true)
    private Rider rider;

    @Column(nullable = false)
    private int balance;

    @Column(name = "updated_at")
    private Instant updatedAt;

    public Long getId() { return id; }
    public Rider getRider() { return rider; }
    public void setRider(Rider rider) { this.rider = rider; }
    public int getBalance() { return balance; }
    public void setBalance(int balance) { this.balance = balance; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
