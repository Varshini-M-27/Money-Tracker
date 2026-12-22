package com.varshh.moneytracker.category;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    @GetMapping("/types")
    public List<String> getCategoryTypes() {
        return List.of("INCOME", "EXPENSE");
    }
}