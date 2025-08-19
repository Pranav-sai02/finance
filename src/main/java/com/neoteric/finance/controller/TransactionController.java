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
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final StatementParser parser;
    private final TransactionService transactionService;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "password", required = false) String password
    ) throws Exception {
        StatementDto dto = parser.parse(file, password);
        transactionService.saveParsedStatement(dto);
        return ResponseEntity.ok("✅ Statement uploaded and transactions saved.");
    }

    @GetMapping
    public List<Transaction> getAll() {
        return transactionService.getAll();
    }
}

