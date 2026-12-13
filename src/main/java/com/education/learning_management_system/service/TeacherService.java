package com.education.learning_management_system.service;

import com.education.learning_management_system.dto.request.TeacherRequestDto;
import com.education.learning_management_system.dto.response.TeacherResponseDto;
import com.education.learning_management_system.entity.Teacher;
import com.education.learning_management_system.exception.BusinessValidationException;
import com.education.learning_management_system.exception.ResourceNotFoundException;
import com.education.learning_management_system.mapper.TeacherMapper;
import com.education.learning_management_system.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    @Transactional
    public TeacherResponseDto create(TeacherRequestDto dto) {
        if (teacherRepository.existsByEmail(dto.email())) {
            throw new BusinessValidationException("Преподаватель с email " + dto.email() + " уже существует");
        }
        Teacher teacher = teacherMapper.toEntity(dto);
        return teacherMapper.toResponseDto(teacherRepository.save(teacher));
    }

    public TeacherResponseDto getById(Long id) {
        Teacher teacher = findTeacherOrThrow(id);
        return teacherMapper.toResponseDto(teacher);
    }

    public Page<TeacherResponseDto> getAll(Pageable pageable) {
        return teacherRepository.findAll(pageable)
                .map(teacherMapper::toResponseDto);
    }

    @Transactional
    public TeacherResponseDto update(Long id, TeacherRequestDto dto) {
        Teacher teacher = findTeacherOrThrow(id);
        if (!teacher.getEmail().equals(dto.email()) && teacherRepository.existsByEmail(dto.email())) {
            throw new BusinessValidationException("Email " + dto.email() + " уже занят");
        }
        teacherMapper.updateEntityFromDto(dto, teacher);
        return teacherMapper.toResponseDto(teacherRepository.save(teacher));
    }

    @Transactional
    public void delete(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new ResourceNotFoundException("Преподаватель с id " + id + " не найден");
        }
        teacherRepository.deleteById(id);
    }

    private Teacher findTeacherOrThrow(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Преподаватель с id " + id + " не найден"));
    }
}
