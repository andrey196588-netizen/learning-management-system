package com.education.learning_management_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CourseRequestDto (
    @NotBlank(message = "Имя не должно быть пустым")
    @Size(max = 200, message = "Название курса не должно превышать 200 символов")
    String title,

    String description,
    @NotNull(message = "ID преподавателя обязателен")
    Long teacherId
    ) {
}

