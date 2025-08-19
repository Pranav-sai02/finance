package com.neoteric.finance.repository;


import com.neoteric.finance.model.LabelRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface LabelRuleRepo extends JpaRepository<LabelRule, Long> {
    List<LabelRule> findByRuleType(LabelRule.Type ruleType);

    List<LabelRule> findByPatternContainingIgnoreCase(String pattern);
}