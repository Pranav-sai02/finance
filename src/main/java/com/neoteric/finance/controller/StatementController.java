package com.neoteric.finance.controller;

import com.neoteric.finance.dto.StatementDto;
import com.neoteric.finance.model.Transaction;
import com.neoteric.finance.service.StatementParser;
import com.neoteric.finance.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class StatementController {

    private final StatementParser parser;
    private final TransactionService transactionService;

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAll();
    }

    @PostMapping("/parse-and-save")
    public ResponseEntity<String> parseAndSave(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "password", required = false) String password
    ) throws Exception {
        StatementDto parsed = parser.parse(file, password);
        transactionService.saveParsedStatement(parsed);
        return ResponseEntity.ok("✅ Statement parsed and transactions saved!");
    }
}
