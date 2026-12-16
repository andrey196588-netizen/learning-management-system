package com.education.learning_management_system.service;

import com.education.learning_management_system.dto.request.CourseRequestDto;
import com.education.learning_management_system.dto.response.CourseResponseDto;
import com.education.learning_management_system.entity.Course;
import com.education.learning_management_system.entity.Teacher;
import com.education.learning_management_system.exception.ResourceNotFoundException;
import com.education.learning_management_system.mapper.CourseMapper;
import com.education.learning_management_system.repository.CourseRepository;
import com.education.learning_management_system.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseService {
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final CourseMapper courseMapper;

    @Transactional
    public CourseResponseDto create(CourseRequestDto dto) {
        Teacher teacher = findTeacherOrThrow(dto.teacherId());
        Course course = courseMapper.toEntity(dto);
        course.setTeacher(teacher);
        return courseMapper.toResponseDto(courseRepository.save(course));
    }

    public CourseResponseDto getById(Long id) {
        return courseMapper.toResponseDto(findCourseOrThrow(id));
    }

    public Page<CourseResponseDto> getAll(Pageable pageable) {
        return courseMapper.toResponseDtoPage(courseRepository.findAllWithTeacherBy(pageable));
    }

    @Transactional
    public CourseResponseDto update(Long id, CourseRequestDto dto) {
        Course course = findCourseOrThrow(id);
        Teacher teacher = findTeacherOrThrow(dto.teacherId());
        courseMapper.updateEntityFromDto(dto, course);
        course.setTeacher(teacher);
        return courseMapper.toResponseDto(courseRepository.save(course));
    }

    @Transactional
    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Курс с id " + id + " не найден");
        }
        courseRepository.deleteById(id);
    }

    private Course findCourseOrThrow(Long id) {
        return courseRepository.findWithTeacherById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс с id " + id + " не найден"));
    }

    private Teacher findTeacherOrThrow(Long teacherId) {
        return teacherRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Преподаватель с id " + teacherId + " не найден"));
    }
}
