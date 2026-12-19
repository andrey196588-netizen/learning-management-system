package com.education.learning_management_system.controller;

import com.education.learning_management_system.dto.request.StudentRequestDto;
import com.education.learning_management_system.dto.response.StudentResponseDto;
import com.education.learning_management_system.service.StudentService;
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
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
@Tag(name = "Students", description = "Управление студентами")
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать студента и зачислить в группы")
    public StudentResponseDto create(@Valid @RequestBody StudentRequestDto dto) {
        return studentService.create(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить студента по ID")
    public StudentResponseDto getById(@PathVariable Long id) {
        return studentService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Получить список студентов с пагинацией")
    public Page<StudentResponseDto> getAll(
            @ParameterObject @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return studentService.getAll(pageable);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные студента и список его групп")
    public StudentResponseDto update(@PathVariable Long id, @Valid @RequestBody StudentRequestDto dto) {
        return studentService.update(id, dto);
    }

    @DeleteMapping("/{studentId}/groups/{groupId}")
    @Operation(summary = "Исключить студента из конкретной группы")
    public StudentResponseDto removeFromGroup(
            @PathVariable Long studentId,
            @PathVariable Long groupId) {
        return studentService.removeFromGroup(studentId, groupId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить студента")
    public void delete(@PathVariable Long id) {
        studentService.delete(id);
    }
}
