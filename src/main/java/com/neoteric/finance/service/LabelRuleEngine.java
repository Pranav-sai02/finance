package com.neoteric.finance.service;

import com.neoteric.finance.model.LabelRule;
import com.neoteric.finance.model.LabelRule.Type;
import com.neoteric.finance.model.Category;
import com.neoteric.finance.repository.LabelRuleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
@RequiredArgsConstructor
public class LabelRuleEngine {

    private final LabelRuleRepo ruleRepo;

    public Category match(String description, StringBuilder outLabel, StringBuilder outConfidence) {
        List<LabelRule> rules = ruleRepo.findAll();

        return rules.stream()
                .filter(r -> matches(description, r))
                .sorted(Comparator.comparingInt(LabelRule::getPriority).reversed()) // highest priority first
                .findFirst()
                .map(rule -> {
                    outLabel.append(rule.getCategory().getName());
                    outConfidence.append(rule.getPriority());
                    return rule.getCategory();
                })
                .orElse(null);
    }

    private boolean matches(String desc, LabelRule rule) {
        String cleaned = desc.toUpperCase().trim();
        String pattern = rule.getPattern().toUpperCase().trim();

        return switch (rule.getRuleType()) {
            case KEYWORD -> cleaned.contains(pattern);
            case REGEX -> cleaned.matches(pattern);
            case VPA, MERCHANT -> cleaned.equals(pattern);
        };
    }
}
