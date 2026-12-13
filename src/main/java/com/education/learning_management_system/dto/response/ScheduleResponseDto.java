package com.education.learning_management_system.dto.response;

import java.time.LocalDateTime;

public record ScheduleResponseDto(
        Long id,
        GroupsResponseDto group,
        TeacherResponseDto teacher,
        CourseResponseDto course,
        LocalDateTime startTime,
        LocalDateTime endTime
) {
}
