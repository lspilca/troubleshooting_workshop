package com.ridingschool.dto;

public record TransferRequest(Long from, Long to, int amount) {}
