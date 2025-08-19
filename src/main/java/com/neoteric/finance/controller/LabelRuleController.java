package com.neoteric.finance.controller;

import com.neoteric.finance.model.LabelRule;
import com.neoteric.finance.service.LabelRuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rules")
@RequiredArgsConstructor
public class LabelRuleController {

    private final LabelRuleService ruleService;

    @GetMapping
    public List<LabelRule> getAll() {
        return ruleService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabelRule> getById(@PathVariable Long id) {
        return ruleService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public LabelRule create(@RequestBody LabelRule rule) {
        return ruleService.create(rule);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LabelRule> update(@PathVariable Long id, @RequestBody LabelRule rule) {
        return ruleService.update(id, rule)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ruleService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    public List<LabelRule> searchByPattern(@RequestParam String q) {
        return ruleService.searchByPattern(q);
    }
}
