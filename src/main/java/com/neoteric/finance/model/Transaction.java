package com.neoteric.finance.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @Column(length = 1000)
    private String description;

    private BigDecimal amount;

    private BigDecimal balance;

    @ManyToOne
    private Category category;

    private Double confidenceScore;

    private Boolean isExcluded = false;
}
