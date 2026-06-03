package com.prashant.api_rate_limit.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prashant.api_rate_limit.service.AnalyticsService;

@RestController
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/api/analytics")
    public Map<String, Long> analytics() {

        return analyticsService.getStats();
    }
}