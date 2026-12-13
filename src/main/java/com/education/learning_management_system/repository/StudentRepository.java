package com.education.learning_management_system.repository;

import com.education.learning_management_system.entity.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

    @Override
    @EntityGraph(attributePaths = {"groups"})
    Optional<Student> findById(Long id);
}
