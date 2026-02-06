package com.study.messaging.application.command;

public class ExecuteJobCommand {

    private final String jobName;
    private final int maxAttempts;

    public ExecuteJobCommand(String jobName, int maxAttempts) {
        this.jobName = jobName;
        this.maxAttempts = maxAttempts;
    }

    public String getJobName() {
        return jobName;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }
}