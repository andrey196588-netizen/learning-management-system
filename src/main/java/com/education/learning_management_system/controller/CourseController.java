package com.education.learning_management_system.controller;

import com.education.learning_management_system.dto.request.CourseRequestDto;
import com.education.learning_management_system.dto.response.CourseResponseDto;
import com.education.learning_management_system.service.CourseService;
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
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
@Tag(name = "Courses", description = "Управление учебными курсами")
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать курс")
    public CourseResponseDto create(@Valid @RequestBody CourseRequestDto dto) {
        return courseService.create(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить курс по ID")
    public CourseResponseDto getById(@PathVariable Long id) {
        return courseService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Получить список курсов с пагинацией")
    public Page<CourseResponseDto> getAll(
            @ParameterObject @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return courseService.getAll(pageable);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные курса")
    public CourseResponseDto update(@PathVariable Long id, @Valid @RequestBody CourseRequestDto dto) {
        return courseService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить курс")
    public void delete(@PathVariable Long id) {
        courseService.delete(id);
    }
}
