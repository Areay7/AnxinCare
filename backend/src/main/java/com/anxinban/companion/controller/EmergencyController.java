package com.anxinban.companion.controller;

import com.anxinban.companion.application.service.EmergencyApplicationService;
import com.anxinban.companion.common.api.ApiResponse;
import com.anxinban.companion.domain.emergency.model.EmergencyEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@RestController
@RequestMapping("/api/emergency")
public class EmergencyController {

    private final EmergencyApplicationService emergencyApplicationService;

    public EmergencyController(EmergencyApplicationService emergencyApplicationService) {
        this.emergencyApplicationService = emergencyApplicationService;
    }

    @GetMapping("/events")
    public ApiResponse<List<EmergencyEvent>> list(@RequestParam(defaultValue = "1") Long userId) {
        return ApiResponse.success(emergencyApplicationService.listByUserId(userId));
    }

    @PostMapping("/events/report")
    public ApiResponse<EmergencyEvent> report(@Valid @RequestBody ReportEmergencyRequest request) {
        EmergencyEvent event = new EmergencyEvent();
        event.setUserId(request.getUserId());
        event.setTriggerSource(request.getTriggerSource());
        event.setTriggerText(request.getTriggerText());
        event.setDetectedLevel(request.getDetectedLevel());
        return ApiResponse.success("风险事件已上报", emergencyApplicationService.report(event));
    }

    public static class ReportEmergencyRequest {
        @NotNull(message = "userId 不能为空")
        private Long userId;
        private String triggerSource;
        @NotBlank(message = "触发内容不能为空")
        private String triggerText;
        private String detectedLevel;

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public String getTriggerSource() {
            return triggerSource;
        }

        public void setTriggerSource(String triggerSource) {
            this.triggerSource = triggerSource;
        }

        public String getTriggerText() {
            return triggerText;
        }

        public void setTriggerText(String triggerText) {
            this.triggerText = triggerText;
        }

        public String getDetectedLevel() {
            return detectedLevel;
        }

        public void setDetectedLevel(String detectedLevel) {
            this.detectedLevel = detectedLevel;
        }
    }
}
