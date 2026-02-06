package com.study.messaging.application.handler;

import com.study.messaging.application.command.ExecuteJobCommand;
import com.study.messaging.application.port.DomainEventPublisher;
import com.study.messaging.application.port.JobExecutionRepository;
import com.study.messaging.domain.event.JobStartedEvent;
import com.study.messaging.domain.model.JobExecution;
import org.springframework.stereotype.Service;

@Service
public class ExecuteJobCommandHandler {

    private final JobExecutionRepository repository;
    private final DomainEventPublisher eventPublisher;

    public ExecuteJobCommandHandler(
            JobExecutionRepository repository,
            DomainEventPublisher eventPublisher
    ) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    public JobExecution handle(ExecuteJobCommand command) {

        JobExecution jobExecution =
                new JobExecution(command.getJobName(), command.getMaxAttempts());

        jobExecution.start();

        repository.save(jobExecution);

        JobStartedEvent event = new JobStartedEvent(
                jobExecution.getId(),
                jobExecution.getJobName(),
                jobExecution.getCurrentAttempt()
        );

        eventPublisher.publish(event);

        return jobExecution;
    }
}
