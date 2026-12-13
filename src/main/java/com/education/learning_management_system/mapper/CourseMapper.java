package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.CourseRequestDto;
import com.education.learning_management_system.dto.response.CourseResponseDto;
import com.education.learning_management_system.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {TeacherMapper.class}
)
public interface CourseMapper {

    CourseResponseDto toResponseDto(Course course);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    Course toEntity(CourseRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    void updateEntityFromDto(CourseRequestDto dto, @MappingTarget Course course);
}
