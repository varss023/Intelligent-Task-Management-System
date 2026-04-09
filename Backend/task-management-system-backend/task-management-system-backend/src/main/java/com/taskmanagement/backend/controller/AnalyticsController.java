package com.taskmanagement.backend.controller;

import com.taskmanagement.backend.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }


    @GetMapping("/{projectId}")
    public Map<String, Object> getAnalytics(@PathVariable Long projectId) {
        return analyticsService.getProjectAnalytics(projectId);
    }
}

