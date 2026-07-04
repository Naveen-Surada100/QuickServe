package com.quickserve.backend.controller;

import com.quickserve.backend.entity.ServiceCategory;
import com.quickserve.backend.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")

public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ServiceCategory addCategory(
            @RequestBody ServiceCategory category
    ) {

        return categoryService.addCategory(category);
    }

    @GetMapping
    public List<ServiceCategory> getAllCategories() {

        return categoryService.getAllCategories();
    }
}