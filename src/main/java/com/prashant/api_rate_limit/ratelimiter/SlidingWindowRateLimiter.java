package com.prashant.api_rate_limit.ratelimiter;

import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class SlidingWindowRateLimiter {

    private static final int MAX_REQUESTS = 5;

    private static final long WINDOW_SIZE =
            60 * 1000;

    private final Map<String, Queue<Long>>
            requestMap =
            new ConcurrentHashMap<>();
    public int getUserCount() {
    	return requestMap.size();
    }

    public boolean allowRequest(String clientId) {

        long currentTime =
                System.currentTimeMillis();

        Queue<Long> requests =
                requestMap.computeIfAbsent(
                        clientId,
                        k -> new LinkedList<>());

        while (!requests.isEmpty()
                && currentTime - requests.peek()
                > WINDOW_SIZE) {

            requests.poll();
        }

        if (requests.size() < MAX_REQUESTS) {

            requests.add(currentTime);

            return true;
        }

        return false;
    }
}