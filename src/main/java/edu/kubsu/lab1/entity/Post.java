package edu.kubsu.lab1.entity;


import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Пост пользователя")
public class Post {

    @Schema(description = "Идентификатор поста", example = "100")
    private Long id;

    @Schema(description = "Идентификатор автора", example = "1")
    private Long authorId;

    @Schema(description = "Текст поста", example = "Мой первый пост в социальной сети")
    private String content;

    @Schema(description = "Дата и время публикации", example = "2026-03-07T12:30:00")
    private LocalDateTime createdAt;

    public Post() {
    }

    public Post(Long id, Long authorId, String content, LocalDateTime createdAt) {
        this.id = id;
        this.authorId = authorId;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}