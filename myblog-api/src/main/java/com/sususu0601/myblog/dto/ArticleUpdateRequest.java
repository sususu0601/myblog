package com.sususu0601.myblog.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ArticleUpdateRequest {
    @Size(max = 255, message = "标题不能超过255个字符")
    private String title;

    @Size(max = 500, message = "简介不能超过500个字符")
    private String summary;

    private String content;

    private Integer status;
}
