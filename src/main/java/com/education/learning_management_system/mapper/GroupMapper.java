package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.GroupsRequestDto;
import com.education.learning_management_system.dto.response.GroupsResponseDto;
import com.education.learning_management_system.entity.Group;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface GroupMapper {

    GroupsResponseDto toResponseDto(Group group);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "students", ignore = true)
    Group toEntity(GroupsRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "students", ignore = true)
    void updateEntityFromDto(GroupsRequestDto dto, @MappingTarget Group group);
}
