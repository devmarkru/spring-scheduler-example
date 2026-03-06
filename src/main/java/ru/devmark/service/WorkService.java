package ru.devmark.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class WorkService {
    @Async
    public void doWork(String schedulerName) throws InterruptedException {
        log.info("Start work for {}", schedulerName);
        TimeUnit.SECONDS.sleep(3);
        log.info("Work completed for {}", schedulerName);
    }
}
