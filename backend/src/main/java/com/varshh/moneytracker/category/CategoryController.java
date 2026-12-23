package com.varshh.moneytracker.category;

import com.varshh.moneytracker.category.dto.CategoryRequest;
import com.varshh.moneytracker.category.dto.CategoryResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<CategoryResponse> getCategories(
            @RequestParam Long userId) {
        return categoryService.findByUserId(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(
        @RequestParam Long userId,
        @Valid @RequestBody CategoryRequest request) {
    return categoryService.create(userId, request);
}

    @PutMapping("/{id}")
    public CategoryResponse updateCategory(
        @PathVariable Long id,
        @RequestParam Long userId,
        @Valid @RequestBody CategoryRequest request) {
    return categoryService.update(id, userId, request);
}

@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void deleteCategory(
        @PathVariable Long id,
        @RequestParam Long userId) {

    categoryService.delete(id, userId);
}
}