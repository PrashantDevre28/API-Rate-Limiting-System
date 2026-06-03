package com.prashant.api_rate_limit.ratelimiter;

import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class FixedWindowRateLimiter {

    private static final int MAX_REQUESTS = 5;
    private static final long WINDOW_SIZE = 60 * 1000;

    private final ConcurrentHashMap<String, Integer> requestCounts =
            new ConcurrentHashMap<>();

    private final ConcurrentHashMap<String, Long> timestamps =
            new ConcurrentHashMap<>();
    
    public int getUserCount() {
    	return requestCounts.size();
    }

    public boolean allowRequest(String key) {

        long currentTime = System.currentTimeMillis();

        timestamps.putIfAbsent(key, currentTime);

        if (currentTime - timestamps.get(key) > WINDOW_SIZE) {

            timestamps.put(key, currentTime);
            requestCounts.put(key, 0);
        }

        requestCounts.putIfAbsent(key, 0);

        int count = requestCounts.get(key);

        if (count >= MAX_REQUESTS) {
            return false;
        }

        requestCounts.put(key, count + 1);

        return true;
    }
}