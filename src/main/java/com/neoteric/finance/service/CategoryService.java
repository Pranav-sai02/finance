package com.neoteric.finance.service;

import com.neoteric.finance.model.Category;
import com.neoteric.finance.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepo categoryRepo;

    public List<Category> getAll() {
        return categoryRepo.findAll();
    }

    public Optional<Category> getById(Long id) {
        return categoryRepo.findById(id);
    }

    public Category create(Category category) {
        category.setIsActive(true);
        return categoryRepo.save(category);
    }

    public Optional<Category> update(Long id, Category updated) {
        return categoryRepo.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setEmoji(updated.getEmoji());
            existing.setSortOrder(updated.getSortOrder());
            existing.setCode(updated.getCode());
            return categoryRepo.save(existing);
        });
    }

    public boolean softDelete(Long id) {
        return categoryRepo.findById(id).map(category -> {
            category.setIsActive(false);
            categoryRepo.save(category);
            return true;
        }).orElse(false);
    }
}
