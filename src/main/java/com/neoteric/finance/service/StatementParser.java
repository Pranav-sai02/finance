package com.neoteric.finance.service;

import com.neoteric.finance.dto.StatementDto;
import com.neoteric.finance.dto.TransactionDto;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
public class StatementParser {

    private final LabelRuleEngine labelRuleEngine; // 🚀 Inject our magic engine

    public StatementDto parse(MultipartFile multipartFile, String password) throws Exception {
        byte[] fileBytes = multipartFile.getBytes();

        try (PDDocument doc = (password == null || password.isBlank())
                ? Loader.loadPDF(fileBytes)
                : Loader.loadPDF(fileBytes, password)) {

            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(doc);

            List<TransactionDto> rows = new ArrayList<>();

            Pattern rowPattern = Pattern.compile(
                    "(\\d{2}-\\d{2}-\\d{4})\\s+" +     // Date
                            "(.+?)\\s+" +              // Description
                            "([\\d,]+\\.\\d{2})\\s+" + // Amount
                            "([\\d,]+\\.\\d{2})"       // Balance
            );

            Matcher matcher = rowPattern.matcher(text);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            while (matcher.find()) {
                LocalDate date = LocalDate.parse(matcher.group(1), formatter);
                String desc = matcher.group(2).trim();
                BigDecimal amt = parseAmount(matcher.group(3));
                BigDecimal bal = parseAmount(matcher.group(4));

                StringBuilder outLabel = new StringBuilder("Uncategorized");
                StringBuilder outConfidence = new StringBuilder("0");

                labelRuleEngine.match(desc, outLabel, outConfidence); // 💡 Apply rules

                rows.add(new TransactionDto(
                        date,
                        desc,
                        amt,
                        bal,
                        outLabel.toString(),
                        Double.parseDouble(outConfidence.toString())
                ));
            }

            if (rows.isEmpty()) {
                return new StatementDto(
                        "Pranav", "XXXX1234",
                        null, null,
                        BigDecimal.ZERO, BigDecimal.ZERO,
                        BigDecimal.ZERO, BigDecimal.ZERO,
                        List.of()
                );
            }

            return new StatementDto(
                    "Pranav", "XXXX1234",
                    rows.get(0).date(), rows.get(rows.size() - 1).date(),
                    rows.get(0).balance(), rows.get(rows.size() - 1).balance(),
                    BigDecimal.ZERO, BigDecimal.ZERO,
                    rows
            );
        }
    }

    private BigDecimal parseAmount(String raw) {
        return new BigDecimal(raw.replace(",", ""));
    }
}
