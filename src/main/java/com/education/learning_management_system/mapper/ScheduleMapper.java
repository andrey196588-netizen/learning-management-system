package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.ScheduleRequestDto;
import com.education.learning_management_system.dto.response.ScheduleResponseDto;
import com.education.learning_management_system.entity.Schedule;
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
        uses = {GroupMapper.class, TeacherMapper.class, CourseMapper.class}
)
public interface ScheduleMapper {

    @Named("toScheduleResponseDto")
    ScheduleResponseDto toResponseDto(Schedule schedule);

    @IterableMapping(qualifiedByName = "toScheduleResponseDto")
    List<ScheduleResponseDto> toResponseDtoList(List<Schedule> schedules);

    default Page<ScheduleResponseDto> toResponseDtoPage(Page<Schedule> page) {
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
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    Schedule toEntity(ScheduleRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    void updateEntityFromDto(ScheduleRequestDto dto, @MappingTarget Schedule schedule);
}
