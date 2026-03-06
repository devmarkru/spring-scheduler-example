package ru.devmark.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "my-scheduler")
public record SchedulerConfig(
        boolean enabled,
        int initialDelaySeconds,
        int fixedDelaySeconds
) {
}
