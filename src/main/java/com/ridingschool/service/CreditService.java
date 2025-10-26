package com.ridingschool.service;

import com.ridingschool.dto.TransferResult;
import com.ridingschool.repository.CreditAccountRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;


@Service
@ConditionalOnProperty(prefix = "exercises.ex4", name = "enabled", havingValue = "true", matchIfMissing = false)
public class CreditService {
    private final CreditAccountRepository repo;
    private final Map<Long, ReentrantLock> locks = new ConcurrentHashMap<>();

    public CreditService(CreditAccountRepository repo) {
        this.repo = repo;
    }

    private ReentrantLock lockFor(long riderId) {
        return locks.computeIfAbsent(riderId, k -> new ReentrantLock());
    }

    @Transactional
    public TransferResult transfer(long from, long to, int amount) {
        if (from == to) throw new IllegalArgumentException("from == to");
        if (amount <= 0) throw new IllegalArgumentException("amount must be > 0");

        ReentrantLock l1 = lockFor(from);
        ReentrantLock l2 = lockFor(to);

        l1.lock();
        try {
            try { Thread.sleep(50); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
            l2.lock();
            try {
                var src = repo.findByRiderId(from).orElseThrow(() -> new NoSuchElementException("src not found"));
                var dst = repo.findByRiderId(to).orElseThrow(() -> new NoSuchElementException("dst not found"));
                if (src.getBalance() < amount) throw new IllegalStateException("insufficient funds");
                src.setBalance(src.getBalance() - amount);
                dst.setBalance(dst.getBalance() + amount);
                return new TransferResult(from, to, amount, src.getBalance(), dst.getBalance());
            } finally {
                l2.unlock();
            }
        } finally {
            l1.unlock();
        }
    }

    public int lockCount() { return locks.size(); }
}
