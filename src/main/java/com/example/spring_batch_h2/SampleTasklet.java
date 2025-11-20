package com.example.spring_batch_h2;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SampleTasklet implements Tasklet {
    @Autowired
    private ServiceA serviceA;

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws InterruptedException {
        log.info("Running Tasklet — Hello Batch!");
        serviceA.doTask();
        serviceA.waitForAll();
        return RepeatStatus.FINISHED;
    }
}
