package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.TeacherRequestDto;
import com.education.learning_management_system.dto.response.TeacherResponseDto;
import com.education.learning_management_system.entity.Teacher;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TeacherMapper {

    @Named("toTeacherResponseDto")
    TeacherResponseDto toResponseDto(Teacher teacher);

    @IterableMapping(qualifiedByName = "toTeacherResponseDto")
    List<TeacherResponseDto> toResponseDtoList(List<Teacher> teachers);

    default Page<TeacherResponseDto> toResponseDtoPage(Page<Teacher> page) {
        return new PageImpl<>(
                toResponseDtoList(page.getContent()),
                page.getPageable(),
                page.getTotalElements()
        );
    }
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    Teacher toEntity(TeacherRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    void updateEntityFromDto(TeacherRequestDto dto, @MappingTarget Teacher teacher);
}