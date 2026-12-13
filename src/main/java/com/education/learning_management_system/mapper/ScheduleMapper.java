package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.ScheduleRequestDto;
import com.education.learning_management_system.dto.response.ScheduleResponseDto;
import com.education.learning_management_system.entity.Schedule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses =
        {GroupMapper.class, TeacherMapper.class, CourseMapper.class}
)
public interface ScheduleMapper {
    ScheduleResponseDto toResponseDto(Schedule schedule);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    Schedule toEntity (ScheduleRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    void updateEntityFromDto(ScheduleRequestDto dto, @MappingTarget Schedule schedule);
}
