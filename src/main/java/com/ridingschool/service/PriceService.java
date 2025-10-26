package com.ridingschool.service;

import com.ridingschool.dto.RiderLevel;
import com.ridingschool.dto.PriceBreakdown;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;


@Service
public class PriceService {

    private static final BigDecimal BASE_PER_LESSON = new BigDecimal("100.00");

    public PriceBreakdown calculatePrice(int lessons, RiderLevel riderLevel) {
        BigDecimal subtotal = BASE_PER_LESSON.multiply(BigDecimal.valueOf(lessons));

        BigDecimal discountRate;
        if (lessons < 10 && riderLevel == RiderLevel.BEGINNER) {
            discountRate = new BigDecimal("0.10");
        } else {
            discountRate = new BigDecimal("0.00");
        }
        BigDecimal discount = subtotal.multiply(discountRate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.subtract(discount);

        return new PriceBreakdown(lessons, riderLevel, BASE_PER_LESSON, subtotal, discount, total);
    }
}
