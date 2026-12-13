package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.StudentRequestDto;
import com.education.learning_management_system.dto.response.StudentResponseDto;
import com.education.learning_management_system.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {GroupMapper.class}
)
public interface StudentMapper {

    StudentResponseDto toResponseDto(Student student);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "groups", ignore = true)
    Student toEntity(StudentRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "groups", ignore = true)
    void updateEntityFromDto(StudentRequestDto dto, @MappingTarget Student student);
}
