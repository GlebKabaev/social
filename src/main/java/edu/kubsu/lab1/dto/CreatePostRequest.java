package edu.kubsu.lab1.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Запрос на создание поста")
@Data
public class CreatePostRequest {

    @NotBlank
    @Size(max = 1000)
    @Schema(description = "Текст поста", example = "Всем привет! Это мой первый пост.")
    private String content;

}