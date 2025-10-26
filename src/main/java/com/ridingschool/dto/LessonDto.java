package com.ridingschool.dto;

import java.time.Instant;

public record LessonDto(
        Long id,
        String title,
        Instant startTime,
        Integer durationMin,
        Long instructorId,
        Integer bookingCount
) {}
