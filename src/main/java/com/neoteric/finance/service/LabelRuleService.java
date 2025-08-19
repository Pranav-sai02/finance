package com.neoteric.finance.service;

import com.neoteric.finance.model.LabelRule;
import com.neoteric.finance.repository.LabelRuleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LabelRuleService {

    private final LabelRuleRepo ruleRepo;

    public List<LabelRule> getAll() {
        return ruleRepo.findAll();
    }

    public Optional<LabelRule> getById(Long id) {
        return ruleRepo.findById(id);
    }

    public LabelRule create(LabelRule rule) {
        return ruleRepo.save(rule);
    }

    public Optional<LabelRule> update(Long id, LabelRule updated) {
        return ruleRepo.findById(id).map(existing -> {
            existing.setRuleType(updated.getRuleType());
            existing.setPattern(updated.getPattern());
            existing.setPriority(updated.getPriority());
            existing.setIsExclude(updated.getIsExclude());
            existing.setCategory(updated.getCategory());
            return ruleRepo.save(existing);
        });
    }

    public void delete(Long id) {
        ruleRepo.deleteById(id);
    }

    public List<LabelRule> searchByPattern(String keyword) {
        return ruleRepo.findByPatternContainingIgnoreCase(keyword);
    }
}
