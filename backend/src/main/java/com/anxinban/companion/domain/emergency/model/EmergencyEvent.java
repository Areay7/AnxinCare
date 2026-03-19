package com.anxinban.companion.domain.emergency.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class EmergencyEvent {

    private Long id;
    private Long userId;
    private String eventNo;
    private String triggerSource;
    private String triggerText;
    private String detectedLevel;
    private String currentState;
    private BigDecimal confidenceScore;
    private String handlingStatus;
    private String voiceGuidanceText;
    private LocalDateTime eventTime;
    private LocalDateTime resolvedAt;

    public EmergencyEvent() {
    }

    public EmergencyEvent(Long id, Long userId, String eventNo, String triggerSource, String triggerText,
                          String detectedLevel, String currentState, BigDecimal confidenceScore,
                          String handlingStatus, String voiceGuidanceText, LocalDateTime eventTime,
                          LocalDateTime resolvedAt) {
        this.id = id;
        this.userId = userId;
        this.eventNo = eventNo;
        this.triggerSource = triggerSource;
        this.triggerText = triggerText;
        this.detectedLevel = detectedLevel;
        this.currentState = currentState;
        this.confidenceScore = confidenceScore;
        this.handlingStatus = handlingStatus;
        this.voiceGuidanceText = voiceGuidanceText;
        this.eventTime = eventTime;
        this.resolvedAt = resolvedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEventNo() {
        return eventNo;
    }

    public void setEventNo(String eventNo) {
        this.eventNo = eventNo;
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

    public String getCurrentState() {
        return currentState;
    }

    public void setCurrentState(String currentState) {
        this.currentState = currentState;
    }

    public BigDecimal getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(BigDecimal confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public String getHandlingStatus() {
        return handlingStatus;
    }

    public void setHandlingStatus(String handlingStatus) {
        this.handlingStatus = handlingStatus;
    }

    public String getVoiceGuidanceText() {
        return voiceGuidanceText;
    }

    public void setVoiceGuidanceText(String voiceGuidanceText) {
        this.voiceGuidanceText = voiceGuidanceText;
    }

    public LocalDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}
