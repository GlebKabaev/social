package edu.kubsu.lab1.controller;



import edu.kubsu.lab1.dto.CreatePostRequest;
import edu.kubsu.lab1.entity.Post;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Tag(name = "Posts", description = "Операции с постами")
@RestController
@RequestMapping("/api/v1/users/{id}/posts")
public class PostController {

    @Operation(summary = "Публикация поста в ленту")
    @PostMapping
    public Post createPost(@PathVariable Long id, @Valid @RequestBody CreatePostRequest request) {
        return new Post(
                100L,
                id,
                request.getContent(),
                LocalDateTime.now()
        );
    }

    @Operation(summary = "Просмотр постов пользователя")
    @GetMapping
    public List<Post> getUserPosts(@PathVariable Long id) {
        return List.of(
                new Post(100L, id, "Мой первый пост", LocalDateTime.now().minusDays(1)),
                new Post(101L, id, "Мой второй пост", LocalDateTime.now())
        );
    }
}