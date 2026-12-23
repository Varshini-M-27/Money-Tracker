package com.varshh.moneytracker.category;

import com.varshh.moneytracker.category.dto.CategoryRequest;
import com.varshh.moneytracker.category.dto.CategoryResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponse> findByUserId(Long userId) {
        return categoryRepository.findByUserId(userId)
            .stream()
            .map(category -> new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getType().name()
            ))
            .toList();
    }

    public CategoryResponse create(Long userId, CategoryRequest request) {
        Category category = new Category(
            userId,
            request.name(),
            request.type()
        );

        Category saved = categoryRepository.save(category);

        return new CategoryResponse(
            saved.getId(),
            saved.getName(),
            saved.getType().name()
        );
    }

    public CategoryResponse update(
        Long id, Long userId, CategoryRequest request) {

    Category category = categoryRepository
        .findByIdAndUserId(id, userId)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Category not found"
        ));

    category.update(request.name(), request.type());

    Category saved = categoryRepository.save(category);

    return new CategoryResponse(
        saved.getId(),
        saved.getName(),
        saved.getType().name()
    );
}

@Transactional
public void delete(Long id, Long userId) {

    Category category = categoryRepository
        .findByIdAndUserId(id, userId)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Category not found"
        ));

    try {
        categoryRepository.delete(category);
        categoryRepository.flush();
    } catch (DataIntegrityViolationException exception) {
        throw new ResponseStatusException(
            HttpStatus.CONFLICT,
            "Category is referenced by a transaction or budget"
        );
    }
}
}