package com.education.learning_management_system.service;

import com.education.learning_management_system.dto.request.StudentRequestDto;
import com.education.learning_management_system.dto.response.StudentResponseDto;
import com.education.learning_management_system.entity.Group;
import com.education.learning_management_system.entity.Student;
import com.education.learning_management_system.exception.BusinessValidationException;
import com.education.learning_management_system.exception.ResourceNotFoundException;
import com.education.learning_management_system.mapper.StudentMapper;
import com.education.learning_management_system.repository.GroupRepository;
import com.education.learning_management_system.repository.StudentRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final StudentMapper studentMapper;

    @Transactional
    public StudentResponseDto create(StudentRequestDto dto) {
        if (studentRepository.existsByEmail(dto.email())) {
            throw new BusinessValidationException("Студент с email " + dto.email() + " уже существует");
        }
        Set<Group> groups = resolveGroups(dto.groupsIds());
        Student student = studentMapper.toEntity(dto);
        student.setGroups(groups);
        return studentMapper.toResponseDto(studentRepository.save(student));
    }

    public StudentResponseDto getById(Long id) {

        return studentMapper.toResponseDto(findStudentOrThrow(id));
    }

    public Page<StudentResponseDto> getAll(Pageable pageable) {
        return studentMapper.toResponseDtoPage(studentRepository.findAllWithGroupsBy(pageable));
    }

    @Transactional
    public StudentResponseDto update(Long id, StudentRequestDto dto) {
        Student student = findStudentOrThrow(id);
        if (!student.getEmail().equals(dto.email()) && studentRepository.existsByEmail(dto.email())) {
            throw new BusinessValidationException("Email " + dto.email() + " уже занят");
        }
        Set<Group> groups = resolveGroups(dto.groupsIds());
        studentMapper.updateEntityFromDto(dto, student);
        student.setGroups(groups);
        return studentMapper.toResponseDto(studentRepository.save(student));
    }

    @Transactional
    public StudentResponseDto removeFromGroup(Long studentId, Long groupId) {
        Student student = findStudentOrThrow(studentId);
        if (student.getGroups().size() <= 1) {
            throw new BusinessValidationException("Нельзя удалить студента из последней группы: он должен состоять минимум в одной группе");
        }
        boolean removed = student.getGroups().removeIf(group -> group.getId().equals(groupId));
        if (!removed) {
            throw new ResourceNotFoundException("Студент не состоит в группе с id " + groupId);
        }
        return studentMapper.toResponseDto(studentRepository.save(student));
    }

    @Transactional
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Студент с id " + id + " не найден");
        }
        studentRepository.deleteById(id);
    }

    private Set<Group> resolveGroups(Set<Long> groupIds) {
        if (groupIds == null || groupIds.isEmpty()) {
            throw new BusinessValidationException("Студент должен состоять минимум в одной группе");
        }
        List<Group> foundGroups = groupRepository.findAllById(groupIds);
        if (foundGroups.size() != groupIds.size()) {
            throw new ResourceNotFoundException("Одна или несколько указанных групп не найдены");
        }
        return new HashSet<>(foundGroups);
    }

    private Student findStudentOrThrow(Long id) {
        return studentRepository.findWithGroupsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с id " + id + " не найден"));
    }
}