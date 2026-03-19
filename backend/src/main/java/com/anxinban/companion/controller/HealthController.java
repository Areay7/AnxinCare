package com.anxinban.companion.controller;

import com.anxinban.companion.common.api.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @GetMapping
    public ApiResponse<Map<String, Object>> health() {
        Map<String, Object> result = new LinkedHashMap<String, Object>();
        result.put("productName", "安心伴");
        result.put("status", "UP");
        result.put("modules", new String[]{"chat", "reminder", "emergency", "user"});
        result.put("architecture", "controller-application-domain-infrastructure");
        return ApiResponse.success(result);
    }
}
