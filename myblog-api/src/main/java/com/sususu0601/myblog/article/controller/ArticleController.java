package com.sususu0601.myblog.article.controller;

import com.sususu0601.myblog.article.entity.Article;
import com.sususu0601.myblog.article.service.ArticleService;
import com.sususu0601.myblog.dto.ArticleCreateRequest;
import com.sususu0601.myblog.dto.ArticleUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/articles")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @GetMapping
    public List<Article> list() {
        return articleService.listAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Article> getById(@PathVariable Long id) {
        Article article = articleService.getById(id);
        if (article == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(article);
    }

    @PostMapping
    public ResponseEntity<Article> create(@Valid @RequestBody ArticleCreateRequest request) {
        Article article = articleService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(article);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Article> update(@PathVariable Long id, @Valid @RequestBody ArticleUpdateRequest request) {
        Article article = articleService.update(id, request);
        if (article == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(article);
    }

    @GetMapping("/categories/{id}/articles")
    public List<Article> getByCategory(@PathVariable Long id) {
        return articleService.getByCategoryId(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (articleService.getById(id) == null) return ResponseEntity.notFound().build();
        articleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
