package com.anxinban.companion.controller;

import com.anxinban.companion.application.service.ReminderApplicationService;
import com.anxinban.companion.common.api.ApiResponse;
import com.anxinban.companion.domain.reminder.model.ReminderTask;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reminders")
public class ReminderController {

    private final ReminderApplicationService reminderApplicationService;

    public ReminderController(ReminderApplicationService reminderApplicationService) {
        this.reminderApplicationService = reminderApplicationService;
    }

    @GetMapping
    public ApiResponse<List<ReminderTask>> list(@RequestParam(defaultValue = "1") Long userId) {
        return ApiResponse.success(reminderApplicationService.listByUserId(userId));
    }

    @PostMapping
    public ApiResponse<ReminderTask> create(@Valid @RequestBody CreateReminderRequest request) {
        ReminderTask reminderTask = new ReminderTask();
        reminderTask.setUserId(request.getUserId());
        reminderTask.setTitle(request.getTitle());
        reminderTask.setContent(request.getContent());
        reminderTask.setReminderType(request.getReminderType());
        reminderTask.setRemindAt(request.getRemindAt());
        reminderTask.setRecurrenceRule(request.getRecurrenceRule());
        reminderTask.setSourceText(request.getSourceText());
        reminderTask.setParsedTimeText(request.getParsedTimeText());
        return ApiResponse.success("提醒创建成功", reminderApplicationService.createReminder(reminderTask));
    }

    public static class CreateReminderRequest {
        @NotNull(message = "userId 不能为空")
        private Long userId;
        @NotBlank(message = "标题不能为空")
        private String title;
        @NotBlank(message = "内容不能为空")
        private String content;
        private String reminderType;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        private LocalDateTime remindAt;
        private String recurrenceRule;
        private String sourceText;
        private String parsedTimeText;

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
    }
}
