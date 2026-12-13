package com.education.learning_management_system.service;

import com.education.learning_management_system.dto.request.ScheduleRequestDto;
import com.education.learning_management_system.dto.response.ScheduleResponseDto;
import com.education.learning_management_system.entity.Course;
import com.education.learning_management_system.entity.Group;
import com.education.learning_management_system.entity.Schedule;
import com.education.learning_management_system.entity.Teacher;
import com.education.learning_management_system.exception.BusinessValidationException;
import com.education.learning_management_system.exception.ResourceNotFoundException;
import com.education.learning_management_system.mapper.ScheduleMapper;
import com.education.learning_management_system.repository.CourseRepository;
import com.education.learning_management_system.repository.GroupRepository;
import com.education.learning_management_system.repository.ScheduleRepository;
import com.education.learning_management_system.repository.TeacherRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;
    private final ScheduleMapper scheduleMapper;

    @Transactional
    public ScheduleResponseDto create(ScheduleRequestDto dto) {
        validateTimeRange(dto.startTime(), dto.endTime());
        Schedule schedule = scheduleMapper.toEntity(dto);
        attachRelations(schedule, dto);
        return scheduleMapper.toResponseDto(scheduleRepository.save(schedule));
    }

    public ScheduleResponseDto getById(Long id) {
        return scheduleMapper.toResponseDto(findScheduleOrThrow(id));
    }

    public Page<ScheduleResponseDto> getAll(Pageable pageable) {
        return scheduleRepository.findAll(pageable)
                .map(scheduleMapper::toResponseDto);
    }

    @Transactional
    public ScheduleResponseDto update(Long id, ScheduleRequestDto dto) {
        validateTimeRange(dto.startTime(), dto.endTime());
        Schedule schedule = findScheduleOrThrow(id);
        scheduleMapper.updateEntityFromDto(dto, schedule);
        attachRelations(schedule, dto);
        return scheduleMapper.toResponseDto(scheduleRepository.save(schedule));
    }

    @Transactional
    public void delete(Long id) {
        if (!scheduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Запись расписания с id " + id + " не найдена");
        }
        scheduleRepository.deleteById(id);
    }

    @Transactional
    @Scheduled(cron = "0 0 3 * * *")
    public void deleteOldSchedules() {
        LocalDateTime oneYearAgo = LocalDateTime.now().minusYears(1);
        int deletedCount = scheduleRepository.deleteAllOlderThan(oneYearAgo);
        log.info("Очистка расписания: удалено {} записей старше {}", deletedCount, oneYearAgo);
    }

    private void validateTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        if (!endTime.isAfter(startTime)) {
            throw new BusinessValidationException("Время окончания занятия должно быть позже времени начала");
        }
    }

    private void attachRelations(Schedule schedule, ScheduleRequestDto dto) {
        Group group = groupRepository.findById(dto.groupId())
                .orElseThrow(() -> new ResourceNotFoundException("Группа с id " + dto.groupId() + " не найдена"));
        Teacher teacher = teacherRepository.findById(dto.teacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Преподаватель с id " + dto.teacherId() + " не найден"));
        Course course = courseRepository.findById(dto.courseId())
                .orElseThrow(() -> new ResourceNotFoundException("Курс с id " + dto.courseId() + " не найден"));

        schedule.setGroup(group);
        schedule.setTeacher(teacher);
        schedule.setCourse(course);
    }

    private Schedule findScheduleOrThrow(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Запись расписания с id " + id + " не найдена"));
    }
}
