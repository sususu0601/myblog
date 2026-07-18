package com.sususu0601.myblog.category.service;

import com.sususu0601.myblog.category.entity.Category;
import com.sususu0601.myblog.dto.CategoryCreateRequest;
import com.sususu0601.myblog.dto.CategoryUpdateRequest;
import java.util.List;

public interface CategoryService {
    List<Category> listAll();
    Category getById(Long id);
    Category create(CategoryCreateRequest request);
    Category update(Long id, CategoryUpdateRequest request);
    void deleteById(Long id);
}
