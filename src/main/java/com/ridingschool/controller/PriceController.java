package com.ridingschool.controller;

import com.ridingschool.dto.RiderLevel;
import com.ridingschool.dto.PriceBreakdown;
import com.ridingschool.service.PriceService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/ex1")
@Validated
@ConditionalOnProperty(value = "exercises.ex1.enabled", havingValue = "true", matchIfMissing = false)
public class PriceController {

    private final PriceService priceService;

    public PriceController(PriceService priceService) {
        this.priceService = priceService;
    }

    @GetMapping("/price")
    public PriceBreakdown price(@RequestParam @Min(1) int lessons,
                                @RequestParam @NotNull RiderLevel riderLevel) {
        return priceService.calculatePrice(lessons, riderLevel);
    }
}
