package com.education.learning_management_system.controller;

import com.education.learning_management_system.dto.request.GroupsRequestDto;
import com.education.learning_management_system.dto.response.GroupsResponseDto;
import com.education.learning_management_system.service.GroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/groups")
@RequiredArgsConstructor
@Tag(name = "Groups", description = "Управление учебными группами")
public class GroupController {

    private final GroupService groupService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать учебную группу")
    public GroupsResponseDto create(@Valid @RequestBody GroupsRequestDto dto) {
        return groupService.create(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить группу по ID")
    public GroupsResponseDto getById(@PathVariable Long id) {
        return groupService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Получить список групп с пагинацией")
    public Page<GroupsResponseDto> getAll(Pageable pageable) {
        return groupService.getAll(pageable);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные группы")
    public GroupsResponseDto update(@PathVariable Long id, @Valid @RequestBody GroupsRequestDto dto) {
        return groupService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить группу")
    public void delete(@PathVariable Long id) {
        groupService.delete(id);
    }
}
