package com.study.messaging.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JobExecutionJpaRepository extends JpaRepository<JobExecutionEntity, UUID> {
}