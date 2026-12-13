package com.education.learning_management_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GroupsRequestDto (
        @NotBlank(message = "Название группы не должно быть пустым")
        @Size(max = 100, message = "Название группы не должно превышать 100 сисволов")
        String name
) {
}

