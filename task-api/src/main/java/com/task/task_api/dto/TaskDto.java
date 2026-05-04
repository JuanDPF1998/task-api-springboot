package com.task.task_api.dto;


import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class TaskDto {

    private Long id;

    @NotBlank(message = "El titulo es obligatorio")
    @Size(max = 100, message = "El título no puede superar los 100 caracteres")
    private String title;

    @Size(max = 500, message = "El titulo no puede superar los 500 caracteres")
    private String description;
    private Boolean completed;
    private LocalDateTime createdAt;
}
