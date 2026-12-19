package com.education.learning_management_system.scheduler;

import com.education.learning_management_system.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ScheduleCleanupScheduler {

    private final ScheduleService scheduleService;

    @Scheduled(cron = "0 0 3 * * *")
    public void cleanupOldSchedules() {
        scheduleService.deleteAllOlderThan();
    }
}
