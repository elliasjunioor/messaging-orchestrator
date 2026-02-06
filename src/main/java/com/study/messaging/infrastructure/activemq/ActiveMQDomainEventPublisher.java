package com.study.messaging.infrastructure.activemq;

import com.study.messaging.application.port.DomainEventPublisher;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class ActiveMQDomainEventPublisher implements DomainEventPublisher {

    private static final String DESTINATION = "job-events-jms";

    private final JmsTemplate jmsTemplate;

    public ActiveMQDomainEventPublisher(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    @Override
    public void publish(Object event) {
        jmsTemplate.convertAndSend(DESTINATION, event);
    }
}
