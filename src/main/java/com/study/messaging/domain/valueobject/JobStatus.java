package com.study.messaging.domain.valueobject;

public enum JobStatus {

    CREATED,
    RUNNING,
    SUCCESS,
    FAILED;

    public boolean isFinal() {
        return this == SUCCESS || this == FAILED;
    }
}