package com.study.messaging.infrastructure.persistence;

import com.study.messaging.application.port.JobExecutionRepository;
import com.study.messaging.domain.model.JobExecution;
import com.study.messaging.domain.valueobject.JobStatus;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaJobExecutionRepository implements JobExecutionRepository {

    private final JobExecutionJpaRepository jpaRepository;

    public JpaJobExecutionRepository(JobExecutionJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public JobExecution save(JobExecution jobExecution) {
        JobExecutionEntity entity = toEntity(jobExecution);
        JobExecutionEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<JobExecution> findById(UUID id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    private JobExecutionEntity toEntity(JobExecution domain) {
        return new JobExecutionEntity(
                domain.getId(),
                domain.getJobName(),
                domain.getStatus().name(),
                domain.getCurrentAttempt(),
                domain.getMaxAttempts(),
                domain.getCreatedAt(),
                domain.getUpdatedAt()
        );
    }

    private JobExecution toDomain(JobExecutionEntity entity) {
        return JobExecution.rehydrate(
                entity.getId(),
                entity.getJobName(),
                JobStatus.valueOf(entity.getStatus()),
                entity.getCurrentAttempt(),
                entity.getMaxAttempts(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
