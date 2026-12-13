package com.education.learning_management_system.dto.response;

public record TeacherResponseDto (
        Long id,
        String firstName,
        String lastName,
        String email
) {
}
