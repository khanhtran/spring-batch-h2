package com.example.spring_batch_h2;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@Slf4j
public class ServiceA {

    private final List<CompletableFuture<String>> futures = new CopyOnWriteArrayList<>();

    @Async("batchExecutor")
    public CompletableFuture<String> doTask() {
        try {
            log.info("task init");
            Thread.sleep(5000);
            log.info("task done");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        CompletableFuture<String> future = CompletableFuture.completedFuture("done");
        futures.add(future);

        return future;
    }

    public void waitForAll() {
        log.info("futures: {}", futures);
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        futures.clear();
    }
}

