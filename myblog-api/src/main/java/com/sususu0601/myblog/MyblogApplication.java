package com.sususu0601.myblog;

import org.springframework.boot.SpringApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan({"com.sususu0601.myblog.mapper", "com.sususu0601.myblog.article.mapper", "com.sususu0601.myblog.category.mapper"})
public class MyblogApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyblogApplication.class, args);
    }
}