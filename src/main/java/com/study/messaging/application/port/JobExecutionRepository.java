package com.study.messaging.application.port;

import com.study.messaging.domain.model.JobExecution;

import java.util.Optional;
import java.util.UUID;

public interface JobExecutionRepository {

    JobExecution save(JobExecution jobExecution);

    Optional<JobExecution> findById(UUID id);
}
