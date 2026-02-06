package com.study.messaging.infrastructure.rabbit;

import com.study.messaging.application.command.ExecuteJobCommand;
import com.study.messaging.application.handler.ExecuteJobCommandHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ExecuteJobRabbitConsumer {

    private final ExecuteJobCommandHandler handler;

    public ExecuteJobRabbitConsumer(ExecuteJobCommandHandler handler) {
        this.handler = handler;
    }

    @RabbitListener(queues = RabbitMQConfig.EXECUTE_JOB_QUEUE)
    public void consume(ExecuteJobCommand command) {
        handler.handle(command);
    }
}