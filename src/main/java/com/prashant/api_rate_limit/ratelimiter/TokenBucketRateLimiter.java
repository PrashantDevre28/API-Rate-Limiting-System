package com.prashant.api_rate_limit.ratelimiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class TokenBucketRateLimiter {

    private static final int CAPACITY = 5;

    private final Map<String, Integer> buckets =
            new ConcurrentHashMap<>();

    public synchronized boolean allowRequest(String clientId) {

        buckets.putIfAbsent(clientId, CAPACITY);

        int tokens = buckets.get(clientId);

        if (tokens > 0) {

            buckets.put(clientId, tokens - 1);

            System.out.println("Remaining Tokens: "
                    + (tokens - 1));

            return true;
        }

        System.out.println("Request Rejected");

        return false;
    }
    public int getUserCount(){
    	return buckets.size();
    }
}