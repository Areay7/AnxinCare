package com.anxinban.companion.domain.reminder.model;

import java.time.LocalDateTime;

public class ReminderTask {

    private Long id;
    private Long userId;
    private String title;
    private String content;
    private String reminderType;
    private LocalDateTime remindAt;
    private String recurrenceRule;
    private String reminderChannel;
    private String status;
    private String sourceText;
    private String parsedTimeText;
    private LocalDateTime lastTriggeredAt;
    private LocalDateTime nextTriggerAt;

    public ReminderTask() {
    }

    public ReminderTask(Long id, Long userId, String title, String content, String reminderType, LocalDateTime remindAt,
                        String recurrenceRule, String reminderChannel, String status, String sourceText,
                        String parsedTimeText, LocalDateTime lastTriggeredAt, LocalDateTime nextTriggerAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.reminderType = reminderType;
        this.remindAt = remindAt;
        this.recurrenceRule = recurrenceRule;
        this.reminderChannel = reminderChannel;
        this.status = status;
        this.sourceText = sourceText;
        this.parsedTimeText = parsedTimeText;
        this.lastTriggeredAt = lastTriggeredAt;
        this.nextTriggerAt = nextTriggerAt;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getReminderType() {
        return reminderType;
    }

    public void setReminderType(String reminderType) {
        this.reminderType = reminderType;
    }

    public LocalDateTime getRemindAt() {
        return remindAt;
    }

    public void setRemindAt(LocalDateTime remindAt) {
        this.remindAt = remindAt;
    }

    public String getRecurrenceRule() {
        return recurrenceRule;
    }

    public void setRecurrenceRule(String recurrenceRule) {
        this.recurrenceRule = recurrenceRule;
    }

    public String getReminderChannel() {
        return reminderChannel;
    }

    public void setReminderChannel(String reminderChannel) {
        this.reminderChannel = reminderChannel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSourceText() {
        return sourceText;
    }

    public void setSourceText(String sourceText) {
        this.sourceText = sourceText;
    }

    public String getParsedTimeText() {
        return parsedTimeText;
    }

    public void setParsedTimeText(String parsedTimeText) {
        this.parsedTimeText = parsedTimeText;
    }

    public LocalDateTime getLastTriggeredAt() {
        return lastTriggeredAt;
    }

    public void setLastTriggeredAt(LocalDateTime lastTriggeredAt) {
        this.lastTriggeredAt = lastTriggeredAt;
    }

    public LocalDateTime getNextTriggerAt() {
        return nextTriggerAt;
    }

    public void setNextTriggerAt(LocalDateTime nextTriggerAt) {
        this.nextTriggerAt = nextTriggerAt;
    }
}
