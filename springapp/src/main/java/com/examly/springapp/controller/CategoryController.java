package com.examly.springapp.controller;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // DAY 6 / DAY 8 - ADD CATEGORY
    @PostMapping
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        if (category == null || category.getCategoryName() == null || category.getCategoryName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(201).body(categoryService.addCategory(category));
    }

    // DAY 6 / DAY 8 - GET ALL CATEGORIES
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    // DAY 7 / DAY 8 - GET CATEGORY BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    // DAY 6 / DAY 8 - UPDATE CATEGORY
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(
        @PathVariable Long id,
        @RequestBody Category category) {

            if (category == null || category.getCategoryName() == null || category.getCategoryName().trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }

            Category updated = categoryService.updateCategory(id, category);
            if (updated == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(updated);
        }

        // DAY 6 - DELETE CATEGORY
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
            categoryService.deleteCategory(id);
            return ResponseEntity.noContent().build();
        }

        // DAY 9 - PAGINATION
        @GetMapping("/page/{page}/{size}")
        public ResponseEntity<Page<Category>> getCategoriesWithPagination(
            @PathVariable int page,
            @PathVariable int size) {
            return ResponseEntity.ok(categoryService.getCategoriesWithPagination(page, size));
        }
    }
    