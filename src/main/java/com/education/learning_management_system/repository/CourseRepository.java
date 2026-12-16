package com.education.learning_management_system.repository;

import com.education.learning_management_system.entity.Course;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @EntityGraph(attributePaths = {"teacher"})
    Page<Course> findAllWithTeacherBy(Pageable pageable);

    @EntityGraph(attributePaths = {"teacher"})
    Optional<Course> findWithTeacherById(Long id);
}
