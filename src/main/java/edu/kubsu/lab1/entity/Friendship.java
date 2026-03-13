package edu.kubsu.lab1.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(description = "Связь дружбы между пользователями")
@Data
@AllArgsConstructor
public class Friendship {

    @Schema(description = "Идентификатор связи", example = "500")
    private Long id;

    @Schema(description = "ID пользователя", example = "1")
    private Long userId;

    @Schema(description = "ID друга", example = "2")
    private Long friendId;


}