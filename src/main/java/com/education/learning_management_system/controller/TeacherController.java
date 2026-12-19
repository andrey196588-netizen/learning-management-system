package com.education.learning_management_system.controller;

import com.education.learning_management_system.dto.request.TeacherRequestDto;
import com.education.learning_management_system.dto.response.TeacherResponseDto;
import com.education.learning_management_system.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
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
@RequestMapping("/api/v1/teachers")
@RequiredArgsConstructor
@Tag(name = "Teachers", description = "Управление преподавателями")
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать преподавателя")
    public TeacherResponseDto create(@Valid @RequestBody TeacherRequestDto dto) {
        return teacherService.create(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить преподавателя по ID")
    public TeacherResponseDto getById(@PathVariable Long id) {
        return teacherService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Получить список преподавателей с пагинацией")
    public Page<TeacherResponseDto> getAll(
            @ParameterObject @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return teacherService.getAll(pageable);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные преподавателя")
    public TeacherResponseDto update(@PathVariable Long id, @Valid @RequestBody TeacherRequestDto dto) {
        return teacherService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить преподавателя")
    public void delete(@PathVariable Long id) {
        teacherService.delete(id);
    }
}
