package com.prashant.api_rate_limit.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.prashant.api_rate_limit.ratelimiter.FixedWindowRateLimiter;
import com.prashant.api_rate_limit.ratelimiter.SlidingWindowRateLimiter;
import com.prashant.api_rate_limit.ratelimiter.TokenBucketRateLimiter;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private FixedWindowRateLimiter fixedWindowRateLimiter;

    @Autowired
    private SlidingWindowRateLimiter slidingWindowRateLimiter;

    @Autowired
    private TokenBucketRateLimiter tokenBucketRateLimiter;

    @GetMapping("/stats")
    public Map<String, Object> getStats() {

        Map<String, Object> stats =
                new HashMap<>();

        stats.put("fixedWindowUsers",
                fixedWindowRateLimiter.getUserCount());

        stats.put("slidingWindowUsers",
                slidingWindowRateLimiter.getUserCount());

        stats.put("tokenBucketUsers",
                tokenBucketRateLimiter.getUserCount());

        return stats;
    }
}