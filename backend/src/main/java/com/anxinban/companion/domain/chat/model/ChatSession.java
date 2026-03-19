package com.anxinban.companion.domain.chat.model;

import java.time.LocalDateTime;

public class ChatSession {

    private Long id;
    private Long userId;
    private String sessionNo;
    private String channel;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private LocalDateTime lastMessageAt;
    private String summaryStatus;

    public ChatSession() {
    }

    public ChatSession(Long id, Long userId, String sessionNo, String channel, LocalDateTime startedAt,
                       LocalDateTime endedAt, LocalDateTime lastMessageAt, String summaryStatus) {
        this.id = id;
        this.userId = userId;
        this.sessionNo = sessionNo;
        this.channel = channel;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
        this.lastMessageAt = lastMessageAt;
        this.summaryStatus = summaryStatus;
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

    public String getSessionNo() {
        return sessionNo;
    }

    public void setSessionNo(String sessionNo) {
        this.sessionNo = sessionNo;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(LocalDateTime endedAt) {
        this.endedAt = endedAt;
    }

    public LocalDateTime getLastMessageAt() {
        return lastMessageAt;
    }

    public void setLastMessageAt(LocalDateTime lastMessageAt) {
        this.lastMessageAt = lastMessageAt;
    }

    public String getSummaryStatus() {
        return summaryStatus;
    }

    public void setSummaryStatus(String summaryStatus) {
        this.summaryStatus = summaryStatus;
    }
}
