package com.education.learning_management_system.controller;

import com.education.learning_management_system.dto.request.ScheduleRequestDto;
import com.education.learning_management_system.dto.response.ScheduleResponseDto;
import com.education.learning_management_system.service.ScheduleService;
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
@RequestMapping("/api/v1/schedules")
@RequiredArgsConstructor
@Tag(name = "Schedules", description = "Управление расписанием занятий")
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать запись в расписании")
    public ScheduleResponseDto create(@Valid @RequestBody ScheduleRequestDto dto) {
        return scheduleService.create(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить запись расписания по ID")
    public ScheduleResponseDto getById(@PathVariable Long id) {
        return scheduleService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Получить расписание с пагинацией")
    public Page<ScheduleResponseDto> getAll(
            @ParameterObject @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return scheduleService.getAll(pageable);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить запись в расписании")
    public ScheduleResponseDto update(@PathVariable Long id, @Valid @RequestBody ScheduleRequestDto dto) {
        return scheduleService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить запись из расписания")
    public void delete(@PathVariable Long id) {
        scheduleService.delete(id);
    }
}
