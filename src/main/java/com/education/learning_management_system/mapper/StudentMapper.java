package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.StudentRequestDto;
import com.education.learning_management_system.dto.response.StudentResponseDto;
import com.education.learning_management_system.entity.Student;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {GroupMapper.class}
)
public interface StudentMapper {

    @Named("toStudentResponseDto")
    StudentResponseDto toResponseDto(Student student);

    @IterableMapping(qualifiedByName = "toStudentResponseDto")
    List<StudentResponseDto> toResponseDtoList(List<Student> students);

    default Page<StudentResponseDto> toResponseDtoPage(Page<Student> page) {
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
    @Mapping(target = "groups", ignore = true)
    Student toEntity(StudentRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "groups", ignore = true)
    void updateEntityFromDto(StudentRequestDto dto, @MappingTarget Student student);
}
