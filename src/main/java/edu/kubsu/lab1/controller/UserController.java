package edu.kubsu.lab1.controller;




import edu.kubsu.lab1.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Users", description = "Операции с пользователями")
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Operation(summary = "Просмотр анкеты пользователя")
    @GetMapping("/{id}")
    public User getUserProfile(@PathVariable Long id) {
        return new User(
                id,
                "Иван",
                "Иванов",
                25,
                "Москва",
                "Люблю Java и backend"
        );
    }
}