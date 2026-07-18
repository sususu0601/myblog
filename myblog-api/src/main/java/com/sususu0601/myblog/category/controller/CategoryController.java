package com.sususu0601.myblog.category.controller;

import com.sususu0601.myblog.category.entity.Category;
import com.sususu0601.myblog.category.service.CategoryService;
import com.sususu0601.myblog.dto.CategoryCreateRequest;
import com.sususu0601.myblog.dto.CategoryUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public List<Category> list() { return categoryService.listAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getById(@PathVariable Long id) {
        Category c = categoryService.getById(id);
        return c == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(c);
    }

    @PostMapping
    public ResponseEntity<Category> create(@Valid @RequestBody CategoryCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> update(@PathVariable Long id, @Valid @RequestBody CategoryUpdateRequest req) {
        Category c = categoryService.update(id, req);
        return c == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (categoryService.getById(id) == null) return ResponseEntity.notFound().build();
        categoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
