package com.education.learning_management_system.repository;

import com.education.learning_management_system.entity.Schedule;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @Override
    @EntityGraph(attributePaths = {"group", "teacher", "course"})
    Page<Schedule> findAll(Pageable pageable);

    @Override
    @EntityGraph(attributePaths = {"group", "teacher", "course"})
    Optional<Schedule> findById(Long id);

    @Modifying
    @Query("DELETE FROM Schedule s WHERE s.endTime < :cutoffDate")
    int deleteAllOlderThan(@Param("cutoffDate") LocalDateTime cutoffDate);
}
