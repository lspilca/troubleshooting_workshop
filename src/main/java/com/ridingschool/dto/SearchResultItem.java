package com.ridingschool.dto;

import java.time.Instant;

public record SearchResultItem(Long id, String title, Instant startTime) {
}
