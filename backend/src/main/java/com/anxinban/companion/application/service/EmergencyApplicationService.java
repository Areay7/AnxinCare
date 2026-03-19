package com.anxinban.companion.application.service;

import com.anxinban.companion.domain.emergency.model.EmergencyEvent;
import com.anxinban.companion.infrastructure.repository.EmergencyRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EmergencyApplicationService {

    private final EmergencyRepository emergencyRepository;

    public EmergencyApplicationService(EmergencyRepository emergencyRepository) {
        this.emergencyRepository = emergencyRepository;
    }

    public List<EmergencyEvent> listByUserId(Long userId) {
        return emergencyRepository.findByUserId(userId);
    }

    public EmergencyEvent report(EmergencyEvent event) {
        if (event.getUserId() == null) {
            throw new IllegalArgumentException("userId 不能为空");
        }
        event.setEventNo("EMG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        if (event.getTriggerSource() == null) {
            event.setTriggerSource("VOICE");
        }
        if (event.getEventTime() == null) {
            event.setEventTime(LocalDateTime.now());
        }
        if (event.getDetectedLevel() == null) {
            event.setDetectedLevel("WARNING");
        }
        if (event.getCurrentState() == null) {
            event.setCurrentState(event.getDetectedLevel());
        }
        if (event.getHandlingStatus() == null) {
            event.setHandlingStatus("OPEN");
        }
        if (event.getConfidenceScore() == null) {
            event.setConfidenceScore(new BigDecimal("75.00"));
        }
        if (event.getVoiceGuidanceText() == null) {
            event.setVoiceGuidanceText("我已经记录当前情况，请先坐下休息并保持通话。");
        }
        return emergencyRepository.save(event);
    }
}
