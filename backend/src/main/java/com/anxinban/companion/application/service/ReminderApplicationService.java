package com.anxinban.companion.application.service;

import com.anxinban.companion.domain.reminder.model.ReminderTask;
import com.anxinban.companion.infrastructure.repository.ReminderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReminderApplicationService {

    private final ReminderRepository reminderRepository;

    public ReminderApplicationService(ReminderRepository reminderRepository) {
        this.reminderRepository = reminderRepository;
    }

    public List<ReminderTask> listByUserId(Long userId) {
        return reminderRepository.findByUserId(userId);
    }

    public ReminderTask createReminder(ReminderTask reminderTask) {
        if (reminderTask.getUserId() == null) {
            throw new IllegalArgumentException("userId 不能为空");
        }
        if (reminderTask.getRemindAt() == null) {
            reminderTask.setRemindAt(LocalDateTime.now().plusHours(1));
        }
        if (reminderTask.getStatus() == null) {
            reminderTask.setStatus("ACTIVE");
        }
        if (reminderTask.getReminderChannel() == null) {
            reminderTask.setReminderChannel("VOICE");
        }
        reminderTask.setNextTriggerAt(reminderTask.getRemindAt());
        return reminderRepository.save(reminderTask);
    }
}
