package com.anxinban.companion.domain.chat.model;

import java.time.LocalDate;

public class ChatSummary {

    private Long id;
    private Long sessionId;
    private Long userId;
    private LocalDate summaryDate;
    private String summaryText;
    private String emotionTag;
    private String riskLevel;
    private String nextAction;

    public ChatSummary() {
    }

    public ChatSummary(Long id, Long sessionId, Long userId, LocalDate summaryDate, String summaryText,
                       String emotionTag, String riskLevel, String nextAction) {
        this.id = id;
        this.sessionId = sessionId;
        this.userId = userId;
        this.summaryDate = summaryDate;
        this.summaryText = summaryText;
        this.emotionTag = emotionTag;
        this.riskLevel = riskLevel;
        this.nextAction = nextAction;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public LocalDate getSummaryDate() {
        return summaryDate;
    }

    public void setSummaryDate(LocalDate summaryDate) {
        this.summaryDate = summaryDate;
    }

    public String getSummaryText() {
        return summaryText;
    }

    public void setSummaryText(String summaryText) {
        this.summaryText = summaryText;
    }

    public String getEmotionTag() {
        return emotionTag;
    }

    public void setEmotionTag(String emotionTag) {
        this.emotionTag = emotionTag;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getNextAction() {
        return nextAction;
    }

    public void setNextAction(String nextAction) {
        this.nextAction = nextAction;
    }
}
