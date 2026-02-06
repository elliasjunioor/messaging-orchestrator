package com.study.messaging.infrastructure.kafka;

import com.study.messaging.application.port.DomainEventPublisher;
import com.study.messaging.domain.event.JobCompletedEvent;
import com.study.messaging.domain.event.JobStartedEvent;
import org.springframework.kafka.core.KafkaTemplate;

public class KafkaDomainEventPublisher implements DomainEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaDomainEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publish(Object event) {

        if (event instanceof JobStartedEvent) {
            kafkaTemplate.send("job-started-events", event);
            return;
        }

        if (event instanceof JobCompletedEvent) {
            kafkaTemplate.send("job-completed-events", event);
            return;
        }

        throw new IllegalArgumentException(
                "Unsupported event type: " + event.getClass()
        );
    }
}
