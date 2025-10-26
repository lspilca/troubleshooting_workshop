package com.ridingschool.dto;

import java.time.Instant;

public record AvatarInfo(Long riderId, long sizeBytes, Instant storedAt) {}
