package com.study.messaging.domain.event;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.UUID;

public class JobStartedEvent {

    private final UUID jobExecutionId;
    private final String jobName;
    private final int attempt;
    private final LocalDateTime occurredAt;

    public JobStartedEvent(UUID jobExecutionId, String jobName, int attempt) {
        this(jobExecutionId, jobName, attempt, LocalDateTime.now());
    }

    @JsonCreator
    public JobStartedEvent(
            @JsonProperty("jobExecutionId") UUID jobExecutionId,
            @JsonProperty("jobName") String jobName,
            @JsonProperty("attempt") int attempt,
            @JsonProperty("occurredAt") LocalDateTime occurredAt
    ) {
        this.jobExecutionId = jobExecutionId;
        this.jobName = jobName;
        this.attempt = attempt;
        this.occurredAt = occurredAt;
    }


    public UUID getJobExecutionId() {
        return jobExecutionId;
    }

    public String getJobName() {
        return jobName;
    }

    public int getAttempt() {
        return attempt;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }
}
