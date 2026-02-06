package com.study.messaging.infrastructure;

import com.study.messaging.application.port.DomainEventPublisher;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Primary
public class CompositeDomainEventPublisher implements DomainEventPublisher {

    private final List<DomainEventPublisher> publishers;

    public CompositeDomainEventPublisher(
            List<DomainEventPublisher> publishers
    ) {
        this.publishers = publishers;
    }

    @Override
    public void publish(Object event) {
        publishers.forEach(publisher -> publisher.publish(event));
    }
}
