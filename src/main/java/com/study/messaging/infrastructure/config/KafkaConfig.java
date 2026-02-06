package com.study.messaging.infrastructure.config;

import com.study.messaging.application.port.DomainEventPublisher;
import com.study.messaging.infrastructure.kafka.KafkaDomainEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
public class KafkaConfig {

    @Bean
    public DomainEventPublisher kafkaDomainEventPublisher(
            KafkaTemplate<String, Object> kafkaTemplate
    ) {
        return new KafkaDomainEventPublisher(kafkaTemplate);
    }
}