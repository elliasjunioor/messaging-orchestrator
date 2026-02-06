package com.study.messaging.infrastructure.kafka;

import com.study.messaging.domain.event.JobStartedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class JobAuditConsumer {

    @KafkaListener(
            topics = "job-started-events",
            groupId = "job-audit-group"
    )
    public void consume(JobStartedEvent event) {
        System.out.println(
                "[AUDIT] Job started: " + event
        );
    }
}
