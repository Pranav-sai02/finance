package com.neoteric.finance.repository;

import com.neoteric.finance.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category, Long> {
    Optional<Category> findByCode(String code);
}
