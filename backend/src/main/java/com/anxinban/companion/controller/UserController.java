package com.anxinban.companion.controller;

import com.anxinban.companion.application.service.UserApplicationService;
import com.anxinban.companion.common.api.ApiResponse;
import com.anxinban.companion.domain.user.model.EmergencyContact;
import com.anxinban.companion.domain.user.model.UserProfile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserApplicationService userApplicationService;

    public UserController(UserApplicationService userApplicationService) {
        this.userApplicationService = userApplicationService;
    }

    @GetMapping("/{userId}")
    public ApiResponse<Map<String, Object>> getProfile(@PathVariable Long userId) {
        UserProfile profile = userApplicationService.getUserProfile(userId);
        List<EmergencyContact> contacts = userApplicationService.getEmergencyContacts(userId);
        Map<String, Object> result = new LinkedHashMap<String, Object>();
        result.put("profile", profile);
        result.put("emergencyContacts", contacts);
        return ApiResponse.success(result);
    }
}
