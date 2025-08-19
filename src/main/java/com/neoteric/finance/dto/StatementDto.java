package com.neoteric.finance.dto;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record StatementDto(
        String accountName,
        String accountNumberMasked,
        LocalDate periodStart,
        LocalDate periodEnd,
        BigDecimal openingBalance,
        BigDecimal closingBalance,
        BigDecimal totalDebits,
        BigDecimal totalCredits,
        List<TransactionDto> transactions
) {}

