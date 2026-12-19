package com.education.learning_management_system.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record ScheduleRequestDto(
        @NotNull(message = "ID группы обязателен")
        Long groupId,

        @NotNull(message = "ID преподавателя обязателен")
        Long teacherId,

        @NotNull(message = "ID курса обязателен")
        Long courseId,

        @NotNull(message = "Время начала занятия обязательно")
        LocalDateTime startTime,

        @NotNull(message = "Время окончания занятия обязательно")
        LocalDateTime endTime
) {
}
