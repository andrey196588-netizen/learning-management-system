package com.education.learning_management_system.mapper;

import com.education.learning_management_system.dto.request.GroupsRequestDto;
import com.education.learning_management_system.dto.response.GroupsResponseDto;
import com.education.learning_management_system.entity.Group;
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
public interface GroupMapper {

    @Named("toGroupResponseDto")
    GroupsResponseDto toResponseDto(Group group);

    @IterableMapping(qualifiedByName = "toGroupResponseDto")
    List<GroupsResponseDto> toResponseDtoList(List<Group> groups);

    default Page<GroupsResponseDto> toResponseDtoPage(Page<Group> page) {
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
    @Mapping(target = "students", ignore = true)
    Group toEntity(GroupsRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "students", ignore = true)
    void updateEntityFromDto(GroupsRequestDto dto, @MappingTarget Group group);
}