package com.study.messaging.application.port;

public interface DomainEventPublisher {

    void publish(Object event);
}
