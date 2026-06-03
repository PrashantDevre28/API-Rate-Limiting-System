package com.prashant.api_rate_limit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.prashant.api_rate_limit.entity.RequestLog;

public interface RequestLogRepository
        extends JpaRepository<RequestLog, Long> {
}