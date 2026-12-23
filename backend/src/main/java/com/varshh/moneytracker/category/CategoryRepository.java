package com.varshh.moneytracker.category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    Optional<Category> findByIdAndUserId(Long id, Long userId);
    List<Category> findByUserId(Long userId);
}