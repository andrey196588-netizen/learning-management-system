package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.TeacherRequestDto;
import com.education.learning_management_system.dto.response.TeacherResponseDto;
import com.education.learning_management_system.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TeacherMapper {

    TeacherResponseDto toResponseDto(Teacher teacher);

    @Mapping(target = "id", ignore = true)
    Teacher toEntity(TeacherRequestDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(TeacherRequestDto dto, @MappingTarget Teacher teacher);
}
