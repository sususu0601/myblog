package com.sususu0601.myblog.category.service.impl;

import com.sususu0601.myblog.category.entity.Category;
import com.sususu0601.myblog.category.mapper.CategoryMapper;
import com.sususu0601.myblog.category.service.CategoryService;
import com.sususu0601.myblog.dto.CategoryCreateRequest;
import com.sususu0601.myblog.dto.CategoryUpdateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<Category> listAll() { return categoryMapper.selectList(null); }

    @Override
    public Category getById(Long id) { return categoryMapper.selectById(id); }

    @Override
    public Category create(CategoryCreateRequest request) {
        Category c = new Category();
        c.setName(request.getName());
        c.setDescription(request.getDescription());
        c.setCreateTime(LocalDateTime.now());
        c.setUpdateTime(LocalDateTime.now());
        categoryMapper.insert(c);
        return c;
    }

    @Override
    public Category update(Long id, CategoryUpdateRequest request) {
        Category c = categoryMapper.selectById(id);
        if (c == null) return null;
        if (request.getName() != null) c.setName(request.getName());
        if (request.getDescription() != null) c.setDescription(request.getDescription());
        c.setUpdateTime(LocalDateTime.now());
        categoryMapper.updateById(c);
        return c;
    }

    @Override
    public void deleteById(Long id) { categoryMapper.deleteById(id); }
}
