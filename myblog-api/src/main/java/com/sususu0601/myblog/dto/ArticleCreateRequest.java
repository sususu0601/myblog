package com.sususu0601.myblog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ArticleCreateRequest {
    @NotBlank(message = "标题不能为空")
    @Size(max = 255, message = "标题不能超过255个字符")
    private String title;

    @Size(max = 500, message = "简介不能超过500个字符")
    private String summary;

    @NotBlank(message = "内容不能为空")
    private String content;

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    private Long categoryId;
}
