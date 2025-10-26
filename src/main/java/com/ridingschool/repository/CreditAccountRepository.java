package com.ridingschool.repository;

import com.ridingschool.domain.CreditAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CreditAccountRepository extends JpaRepository<CreditAccount, Long> {
    Optional<CreditAccount> findByRiderId(Long riderId);
}
