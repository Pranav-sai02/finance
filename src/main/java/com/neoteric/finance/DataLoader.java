package com.neoteric.finance;

import com.neoteric.finance.model.Category;
import com.neoteric.finance.model.LabelRule;
import com.neoteric.finance.model.LabelRule.Type;
import com.neoteric.finance.repository.CategoryRepo;
import com.neoteric.finance.repository.LabelRuleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements ApplicationRunner {

    private final CategoryRepo categoryRepo;
    private final LabelRuleRepo labelRuleRepo;

    @Override
    public void run(ApplicationArguments args) {
        seedCategories();
        seedLabelRules();
    }

    private void seedCategories() {
        if (categoryRepo.count() == 0) {
            categoryRepo.saveAll(List.of(
                    cat("groceries", "Groceries", "🛒", 1),
                    cat("pets", "Pets", "🐾", 2),
                    cat("food", "Food Delivery", "🍔", 3),
                    cat("fees", "Bank Fees", "🏦", 4),
                    cat("bnpl", "Buy Now Pay Later", "💳", 5),
                    cat("misc", "Uncategorized", "❓", 99)
            ));
            System.out.println("✅ Seeded default categories.");
        }
    }

    private void seedLabelRules() {
        if (labelRuleRepo.count() == 0) {
            labelRuleRepo.saveAll(List.of(
                    rule("DMART", "groceries", 90),
                    rule("BIGBASKET", "groceries", 90),
                    rule("JIO MART", "groceries", 85),
                    rule("SWIGGY", "food", 90),
                    rule("ZOMATO", "food", 90),
                    rule("SIMPL", "bnpl", 85),
                    rule("LAZYPAY", "bnpl", 85),
                    rule("HEADSUPFORTAILS", "pets", 80),
                    rule("PEDIGREE", "pets", 80),
                    rule("AQB CHARGE", "fees", 90),
                    rule("IMPS CHARGE", "fees", 90)
            ));
            System.out.println("✅ Seeded default label rules.");
        }
    }

    private Category cat(String code, String name, String emoji, int sortOrder) {
        Category c = new Category();
        c.setCode(code);
        c.setName(name);
        c.setEmoji(emoji);
        c.setSortOrder(sortOrder);
        c.setIsActive(true);
        return c;
    }

    private LabelRule rule(String pattern, String categoryCode, int priority) {
        LabelRule r = new LabelRule();
        r.setCode(categoryCode + "-" + pattern.toLowerCase().replaceAll("\\s+", "-")); // 👈 dynamic + unique
        r.setRuleType(Type.KEYWORD);
        r.setPattern(pattern);
        r.setPriority(priority);
        r.setIsExclude(false);
        r.setCategory(categoryRepo.findByCode(categoryCode).orElseThrow());
        return r;
    }
}
