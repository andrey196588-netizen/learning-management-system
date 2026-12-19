package com.education.learning_management_system.repository;

import com.education.learning_management_system.entity.Student;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

    @EntityGraph(attributePaths = {"groups"})
    Page<Student> findAllWithGroupsBy(Pageable pageable);

    @EntityGraph(attributePaths = {"groups"})
    Optional<Student> findWithGroupsById(Long id);
}
