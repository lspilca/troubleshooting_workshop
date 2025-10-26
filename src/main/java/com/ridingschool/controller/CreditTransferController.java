package com.ridingschool.controller;

import com.ridingschool.dto.StressResult;
import com.ridingschool.dto.TransferResult;
import com.ridingschool.service.CreditService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;


@RestController
@RequestMapping("/ex4")
@Validated
@ConditionalOnProperty(prefix = "exercises.ex4", name = "enabled", havingValue = "true", matchIfMissing = false)
public class CreditTransferController {

    private final CreditService creditService;
    private final ExecutorService pool = Executors.newFixedThreadPool(16);

    public CreditTransferController(CreditService creditService) {
        this.creditService = creditService;
    }

    @PostMapping("/transfer")
    public TransferResult transfer(@RequestParam("from") @NotNull @Min(1) Long from,
                                   @RequestParam("to") @NotNull @Min(1) Long to,
                                   @RequestParam("amount") @NotNull @Min(1) Integer amount) {
        return creditService.transfer(from, to, amount);
    }

    @PostMapping("/stress")
    public StressResult stress(
            @RequestParam(defaultValue = "1") long a,
            @RequestParam(defaultValue = "2") long b,
            @RequestParam(defaultValue = "50") int amount,
            @RequestParam(defaultValue = "20") int pairs) {

        List<Callable<Void>> tasks = new ArrayList<>();
        for (int i = 0; i < pairs; i++) {
            tasks.add(() -> { creditService.transfer(a, b, amount); return null; });
            tasks.add(() -> { creditService.transfer(b, a, amount); return null; });
        }

        int submitted = tasks.size();
        int completed = 0;
        int failedOrTimedOut = 0;

        try {
            List<Future<Void>> futures = pool.invokeAll(tasks, 2, TimeUnit.SECONDS);
            for (Future<Void> f : futures) {
                if (f.isCancelled()) {
                    failedOrTimedOut++;
                } else {
                    try {
                        f.get(10, TimeUnit.MILLISECONDS);
                        completed++;
                    } catch (Exception e) {
                        failedOrTimedOut++;
                    }
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return new StressResult(submitted, completed, failedOrTimedOut);
    }
}
