package com.study.messaging.domain.event;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.UUID;

public class JobCompletedEvent {

    private final UUID jobExecutionId;
    private final boolean success;
    private final LocalDateTime occurredAt;

    public JobCompletedEvent(UUID jobExecutionId, boolean success) {
        this(jobExecutionId, success, LocalDateTime.now());
    }
    @JsonCreator
    public JobCompletedEvent(
            @JsonProperty("jobExecutionId") UUID jobExecutionId,
            @JsonProperty("success") boolean success,
            @JsonProperty("occurredAt") LocalDateTime occurredAt
    ) {
        this.jobExecutionId = jobExecutionId;
        this.success = success;
        this.occurredAt = occurredAt;
    }

    public UUID getJobExecutionId() {
        return jobExecutionId;
    }

    public boolean isSuccess() {
        return success;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }
}