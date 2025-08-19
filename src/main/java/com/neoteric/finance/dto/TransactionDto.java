package com.neoteric.finance.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionDto(
        LocalDate date,
        String description,
        BigDecimal amount,
        BigDecimal balance,
        String label,
        double confidence
) {}