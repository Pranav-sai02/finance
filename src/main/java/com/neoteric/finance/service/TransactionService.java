package com.neoteric.finance.service;

import com.neoteric.finance.dto.StatementDto;
import com.neoteric.finance.model.Transaction;
import com.neoteric.finance.repository.TransactionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepo transactionRepo;
    private final LabelRuleEngine labelRuleEngine;

    public void saveParsedStatement(StatementDto dto) {
        List<Transaction> txns = dto.transactions().stream().map(row -> {
            StringBuilder label = new StringBuilder();
            StringBuilder confidence = new StringBuilder();

            var matchedCategory = labelRuleEngine.match(row.description(), label, confidence);

            return Transaction.builder()
                    .date(row.date())
                    .description(row.description())
                    .amount(row.amount())
                    .balance(row.balance())
                    .category(matchedCategory)
                    .confidenceScore(Double.parseDouble(confidence.toString()))
                    .isExcluded(false)
                    .build();
        }).toList();

        transactionRepo.saveAll(txns);
    }

    public List<Transaction> getAll() {
        return transactionRepo.findAll();
    }
}
