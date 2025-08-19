package com.neoteric.finance.model;

import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor
public class LabelRule {

    public enum Type { KEYWORD, REGEX, VPA, MERCHANT }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    @Enumerated(EnumType.STRING)
    private Type ruleType;

    @Column(length = 512, nullable = false)
    private String pattern;

    @ManyToOne(optional = false)
    private Category category;

    private Integer priority = 50;
    private Boolean isExclude = false;
}
