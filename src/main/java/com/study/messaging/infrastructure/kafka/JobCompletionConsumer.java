package com.study.messaging.infrastructure.kafka;

import com.study.messaging.application.port.JobExecutionRepository;
import com.study.messaging.domain.event.JobCompletedEvent;
import com.study.messaging.domain.model.JobExecution;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class JobCompletionConsumer {

    private final JobExecutionRepository repository;

    public JobCompletionConsumer(JobExecutionRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(
            topics = "job-completed-events",
            groupId = "job-completion-group"
    )
    public void consume(JobCompletedEvent event) {

        JobExecution jobExecution = repository.findById(event.getJobExecutionId())
                .orElseThrow(() -> new IllegalStateException(
                        "JobExecution not found: " + event.getJobExecutionId()
                ));

        if (event.isSuccess()) {
            jobExecution.finishSuccess();
        } else {
            jobExecution.finishFailure();
        }

        repository.save(jobExecution);

        System.out.println(
                "[COMPLETION] Job " + jobExecution.getId() + " -> " + jobExecution.getStatus()
        );
    }
}
