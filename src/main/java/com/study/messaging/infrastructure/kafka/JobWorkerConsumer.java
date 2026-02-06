package com.study.messaging.infrastructure.kafka;
import com.study.messaging.application.port.DomainEventPublisher;
import com.study.messaging.domain.event.JobCompletedEvent;
import com.study.messaging.domain.event.JobStartedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class JobWorkerConsumer {

    private final DomainEventPublisher eventPublisher;

    public JobWorkerConsumer(DomainEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @KafkaListener(
            topics = "job-started-events",
            groupId = "job-worker-group"
    )
    public void consume(JobStartedEvent event) {

        System.out.println(
                "[WORKER] Executing job: " + event.getJobName()
        );
        try {
            Thread.sleep(60_000);
        } catch (InterruptedException ignored) {
        }

        JobCompletedEvent completedEvent =
                new JobCompletedEvent(event.getJobExecutionId(), true);

        eventPublisher.publish(completedEvent);

        System.out.println(
                "[WORKER] Job completed: " + event.getJobExecutionId()
        );
    }
}