package com.example.library.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import java.util.concurrent.Executor;
@Configuration
public class AsyncConfig {
    @Value("${library.notification.core-pool-size:4}")
    private int corePoolSize;
    @Value("${library.notification.max-pool-size:8}")
    private int maxPoolSize;
    @Value("${library.notification.queue-capacity:500}")
    private int queueCapacity;
    @Bean(name = "notificationExecutor")
    public Executor notificationExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(queueCapacity);
        executor.setThreadNamePrefix("notif-");
        executor.initialize();
        return executor;
    }
}