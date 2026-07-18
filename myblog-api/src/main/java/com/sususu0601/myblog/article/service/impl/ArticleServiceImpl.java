package com.sususu0601.myblog.article.service.impl;

import com.sususu0601.myblog.article.entity.Article;
import com.sususu0601.myblog.article.mapper.ArticleMapper;
import com.sususu0601.myblog.article.service.ArticleService;
import com.sususu0601.myblog.dto.ArticleCreateRequest;
import com.sususu0601.myblog.dto.ArticleUpdateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public List<Article> listAll() {
        return articleMapper.selectList(null);
    }

    @Override
    public Article getById(Long id) {
        return articleMapper.selectById(id);
    }

    @Override
    public Article create(ArticleCreateRequest request) {
        Article article = new Article();
        article.setTitle(request.getTitle());
        article.setSummary(request.getSummary());
        article.setContent(request.getContent());
        article.setUserId(request.getUserId());
        article.setCategoryId(request.getCategoryId());
        article.setStatus(1);
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());
        articleMapper.insert(article);
        return article;
    }

    @Override
    public Article update(Long id, ArticleUpdateRequest request) {
        Article article = articleMapper.selectById(id);
        if (article == null) return null;
        if (request.getTitle() != null) article.setTitle(request.getTitle());
        if (request.getSummary() != null) article.setSummary(request.getSummary());
        if (request.getContent() != null) article.setContent(request.getContent());
        if (request.getStatus() != null) article.setStatus(request.getStatus());
        article.setUpdateTime(LocalDateTime.now());
        articleMapper.updateById(article);
        return article;
    }

    @Override
    public void deleteById(Long id) {
        articleMapper.deleteById(id);
    }

    @Override
    public List<Article> getByCategoryId(Long categoryId) {
        return articleMapper.selectList(new LambdaQueryWrapper<Article>().eq(Article::getCategoryId, categoryId));
    }
}
