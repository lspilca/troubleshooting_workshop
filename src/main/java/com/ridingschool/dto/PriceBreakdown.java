package com.ridingschool.dto;

import java.math.BigDecimal;


public record PriceBreakdown(
        int lessons,
        RiderLevel riderLevel,
        BigDecimal basePerLesson,
        BigDecimal subtotal,
        BigDecimal discount,
        BigDecimal total
) {}
