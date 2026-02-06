package com.study.messaging.domain.model;

import com.study.messaging.domain.valueobject.JobStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class JobExecution {

    private UUID id;
    private final String jobName;
    private JobStatus status;
    private int currentAttempt;
    private final int maxAttempts;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public JobExecution(String jobName, int maxAttempts) {
        this.id = UUID.randomUUID();
        this.jobName = jobName;
        this.status = JobStatus.CREATED;
        this.currentAttempt = 0;
        this.maxAttempts = maxAttempts;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public static JobExecution rehydrate(
            UUID id,
            String jobName,
            JobStatus status,
            int currentAttempt,
            int maxAttempts,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        JobExecution execution = new JobExecution(jobName, maxAttempts);
        execution.id = id;
        execution.status = status;
        execution.currentAttempt = currentAttempt;
        execution.updatedAt = updatedAt;
        return execution;
    }

    public void start() {
        if (status != JobStatus.CREATED && status != JobStatus.FAILED) {
            throw new IllegalStateException("Job cannot be started from status " + status);
        }
        this.status = JobStatus.RUNNING;
        this.currentAttempt++;
        this.updatedAt = LocalDateTime.now();
    }

    public void finishSuccess() {
        this.status = JobStatus.SUCCESS;
        this.updatedAt = LocalDateTime.now();
    }

    public void finishFailure() {
        this.status = JobStatus.FAILED;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean canRetry() {
        return currentAttempt < maxAttempts;
    }

    public UUID getId() {
        return id;
    }

    public String getJobName() {
        return jobName;
    }

    public JobStatus getStatus() {
        return status;
    }

    public int getCurrentAttempt() {
        return currentAttempt;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
