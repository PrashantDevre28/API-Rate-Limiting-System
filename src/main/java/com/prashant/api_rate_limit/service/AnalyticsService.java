package com.prashant.api_rate_limit.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    private long totalRequests = 0;
    private long allowedRequests = 0;
    private long blockedRequests = 0;

    public synchronized void recordAllowed() {
        totalRequests++;
        allowedRequests++;
    }

    public synchronized void recordBlocked() {
        totalRequests++;
        blockedRequests++;
    }

    public Map<String, Long> getStats() {

        Map<String, Long> stats =
                new HashMap<>();

        stats.put("totalRequests",
                totalRequests);

        stats.put("allowedRequests",
                allowedRequests);

        stats.put("blockedRequests",
                blockedRequests);

        return stats;
    }
}