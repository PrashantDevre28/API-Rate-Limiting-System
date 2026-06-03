package com.prashant.api_rate_limit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.prashant.api_rate_limit.ratelimiter.FixedWindowRateLimiter;
import com.prashant.api_rate_limit.ratelimiter.SlidingWindowRateLimiter;
import com.prashant.api_rate_limit.ratelimiter.TokenBucketRateLimiter;
import com.prashant.api_rate_limit.secuirity.JwtUtil;
import com.prashant.api_rate_limit.service.AnalyticsService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class TestController {

    @Autowired
    private FixedWindowRateLimiter rateLimiter;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private SlidingWindowRateLimiter slidingWindowRateLimiter;
    @Autowired
    private TokenBucketRateLimiter tokenBucketRateLimiter;
    @Autowired
    private AnalyticsService analyticsService;
    
    @GetMapping("/test")
    public ResponseEntity<String> testApi(HttpServletRequest request) {

        String clientId = request.getRemoteAddr();

        if (!rateLimiter.allowRequest(clientId)) {

            analyticsService.recordBlocked();

            return ResponseEntity
                    .status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Rate limit exceeded. Try again later.");
        }

        analyticsService.recordAllowed();
        return ResponseEntity.ok("Request allowed!");
    }
    
    @GetMapping("/sliding-test")
    public ResponseEntity<String> slidingTest(
            HttpServletRequest request) {

        String clientId = request.getRemoteAddr();

        if (!slidingWindowRateLimiter.allowRequest(clientId)) {

            analyticsService.recordBlocked();

            return ResponseEntity
                    .status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Sliding Window Limit Exceeded");
        }
        analyticsService.recordAllowed();
        return ResponseEntity.ok("Sliding Window Request Allowed");
    }
    
    @GetMapping("/token-bucket-test")
    public ResponseEntity<String> tokenBucketTest(HttpServletRequest request){
    	String clientId = request.getRemoteAddr();
    	if (!slidingWindowRateLimiter.allowRequest(clientId)) {

    	    analyticsService.recordBlocked();

    	    return ResponseEntity
    	            .status(HttpStatus.TOO_MANY_REQUESTS)
    	            .body("Tocken Bucket Limit Exceeded");
    	}

    	analyticsService.recordAllowed();

    	return ResponseEntity
    	        .ok("Token Bucket Request Allowed");
    }
    
    @GetMapping("/token-test")
    public String tokenTest(@RequestParam String token) {
    	return jwtUtil.extractEmail(token);
    }
}