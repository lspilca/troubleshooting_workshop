package com.ridingschool.dto;

public record TransferResult(Long from, Long to, int amount, int fromBalance, int toBalance) {}
