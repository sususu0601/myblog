package com.sususu0601.myblog.article.service;

import com.sususu0601.myblog.article.entity.Article;
import com.sususu0601.myblog.dto.ArticleCreateRequest;
import com.sususu0601.myblog.dto.ArticleUpdateRequest;
import java.util.List;

public interface ArticleService {
    List<Article> listAll();
    Article getById(Long id);
    Article create(ArticleCreateRequest request);
    Article update(Long id, ArticleUpdateRequest request);
    void deleteById(Long id);
    java.util.List<Article> getByCategoryId(Long categoryId);
}
