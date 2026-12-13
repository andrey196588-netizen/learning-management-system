package com.education.learning_management_system.service;

import com.education.learning_management_system.dto.request.GroupsRequestDto;
import com.education.learning_management_system.dto.response.GroupsResponseDto;
import com.education.learning_management_system.entity.Group;
import com.education.learning_management_system.exception.BusinessValidationException;
import com.education.learning_management_system.exception.ResourceNotFoundException;
import com.education.learning_management_system.mapper.GroupMapper;
import com.education.learning_management_system.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GroupService {
    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    @Transactional
    public GroupsResponseDto create(GroupsRequestDto dto) {
        if (groupRepository.existsByName(dto.name())) {
            throw new BusinessValidationException("Группа с названием '" + dto.name() + "' уже существует");
        }
        Group group = groupMapper.toEntity(dto);
        return groupMapper.toResponseDto(groupRepository.save(group));
    }

    public GroupsResponseDto getById(Long id) {
        return groupMapper.toResponseDto(findGroupOrThrow(id));
    }

    public Page<GroupsResponseDto> getAll(Pageable pageable) {
        return groupRepository.findAll(pageable)
                .map(groupMapper::toResponseDto);
    }

    @Transactional
    public GroupsResponseDto update(Long id, GroupsRequestDto dto) {
        Group group = findGroupOrThrow(id);
        if (!group.getName().equals(dto.name()) && groupRepository.existsByName(dto.name())) {
            throw new BusinessValidationException("Группа с названием '" + dto.name() + "' уже существует");
        }
        groupMapper.updateEntityFromDto(dto, group);
        return groupMapper.toResponseDto(groupRepository.save(group));
    }

    @Transactional
    public void delete(Long id) {
        if (!groupRepository.existsById(id)) {
            throw new ResourceNotFoundException("Группа с id " + id + " не найдена");
        }
        groupRepository.deleteById(id);
    }

    private Group findGroupOrThrow(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Группа с id " + id + " не найдена"));
    }
}
