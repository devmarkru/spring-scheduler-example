package ru.devmark.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.devmark.config.SchedulerConfig;
import ru.devmark.service.WorkService;

import java.util.concurrent.TimeUnit;

@Slf4j
@Component
@RequiredArgsConstructor
public class WorkScheduler {
    private final WorkService workService;
    private final SchedulerConfig schedulerConfig;

    @Scheduled(initialDelay = 3000, fixedDelay = 5000)
    public void simpleScheduler() throws InterruptedException {
        workService.doWork("simpleScheduler");
    }

    @Scheduled(
            initialDelayString = "${my-scheduler.initial-delay-seconds}",
            fixedDelayString = "${my-scheduler.fixed-delay-seconds}",
            timeUnit = TimeUnit.SECONDS
    )
    public void parametrizedScheduler() throws InterruptedException {
        if (schedulerConfig.enabled()) {
            workService.doWork("parametrizedScheduler");
        } else {
            log.warn("Scheduler disabled. Do nothing");
        }
    }

    @Scheduled(cron = "0 * * * * *")
    public void cronScheduler() throws InterruptedException {
        workService.doWork("cronScheduler");
    }
}
