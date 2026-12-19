package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.CourseRequestDto;
import com.education.learning_management_system.dto.response.CourseResponseDto;
import com.education.learning_management_system.entity.Course;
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
        uses = {TeacherMapper.class}
)
public interface CourseMapper {

    @Named("toCourseResponseDto")
    CourseResponseDto toResponseDto(Course course);

    @IterableMapping(qualifiedByName = "toCourseResponseDto")
    List<CourseResponseDto> toResponseDtoList(List<Course> courses);

    default Page<CourseResponseDto> toResponseDtoPage(Page<Course> page) {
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
    @Mapping(target = "teacher", ignore = true)
    Course toEntity(CourseRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    void updateEntityFromDto(CourseRequestDto dto, @MappingTarget Course course);
}
