package com.education.learning_management_system.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record StudentRequestDto (
        @NotBlank(message = "Имя не должно быть пустым")
        @Size(max = 100, message = "Имя не должно превышать 100 символов")
        String firstName,

        @NotBlank(message = "Фамилия не должна быть пустой")
        @Size(max = 100, message = "Фамилия не должна превышать 100 символов")
        String lastName,

        @NotBlank(message = "Email обязателен")
        @Size(max = 255, message = "Email не должен превышать 255 символов")
        @Email(message = "Некорректный формат email")
        String email,

        @NotEmpty(message = "Студент должен состоять хотя бы в одной группе")
        Set<Long> groupsIds
) {
}

