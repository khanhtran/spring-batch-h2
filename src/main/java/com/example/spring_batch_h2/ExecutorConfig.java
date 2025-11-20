package com.example.spring_batch_h2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class ExecutorConfig {
    @Bean(name = "batchExecutor", destroyMethod = "shutdown")
    public ExecutorService executorConfig() {
        return Executors.newFixedThreadPool(10);
    }
}
