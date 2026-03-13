package edu.kubsu.lab1.controller;


import edu.kubsu.lab1.entity.User;
import edu.kubsu.lab1.entity.Friendship;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Friends", description = "Операции с друзьями")
@RestController
@RequestMapping("/api/v1/users/{id}/friends")
public class FriendController {

    @Operation(summary = "Просмотр списка друзей пользователя")
    @GetMapping
    public List<User> getFriends(@PathVariable Long id) {
        return List.of(
                new User(2L, "Петр", "Петров", 27, "Санкт-Петербург", "Друг пользователя"),
                new User(3L, "Анна", "Сидорова", 24, "Казань", "Еще один друг")
        );
    }

    @Operation(summary = "Добавление в друзья")
    @PostMapping("/{friendId}")
    public ResponseEntity<Friendship> addFriend(@PathVariable Long id, @PathVariable Long friendId) {
        Friendship friendship = new Friendship(1L, id, friendId);
        return ResponseEntity.ok(friendship);
    }

    @Operation(summary = "Удаление из друзей")
    @DeleteMapping("/{friendId}")
    public ResponseEntity<Void> removeFriend(@PathVariable Long id, @PathVariable Long friendId) {
        return ResponseEntity.noContent().build();
    }
}
