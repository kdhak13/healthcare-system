package com.healthcare.healthcaresystem.monitoring;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/health")
public class HealthController {

    @Autowired
    private SystemHealthService healthService;

    @GetMapping
    public Map<String, Object> getHealth() {
        Map<String, Object> data = new HashMap<>();
        data.put("cpuLoad", healthService.getCpuLoad());
        data.put("freeMemory", healthService.getFreeMemory());
        data.put("totalMemory", healthService.getTotalMemory());
        return data;
    }
}