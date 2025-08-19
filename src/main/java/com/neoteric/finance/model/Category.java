package com.neoteric.finance.model;

import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor
public class Category {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;             // machine slug: groceries

    @Column(nullable = false)
    private String name;             // display: Groceries

    private String emoji;            // optional

    private Integer sortOrder = 0;

    private Boolean isActive = true;
}
