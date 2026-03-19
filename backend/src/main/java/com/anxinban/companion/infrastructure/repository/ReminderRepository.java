package com.anxinban.companion.infrastructure.repository;

import com.anxinban.companion.domain.reminder.model.ReminderTask;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ReminderRepository {

    private final AtomicLong idGenerator = new AtomicLong(2L);
    private final CopyOnWriteArrayList<ReminderTask> reminders = new CopyOnWriteArrayList<ReminderTask>();

    public ReminderRepository() {
        reminders.add(new ReminderTask(1L, 1L, "早晨服药提醒", "请在早餐后服用降压药。", "MEDICATION",
                LocalDateTime.of(2026, 3, 19, 8, 30),
                "FREQ=DAILY;BYHOUR=8;BYMINUTE=30", "VOICE", "ACTIVE",
                "每天早上八点半提醒我吃药", "每天 08:30",
                LocalDateTime.of(2026, 3, 19, 8, 30),
                LocalDateTime.of(2026, 3, 20, 8, 30)));
        reminders.add(new ReminderTask(2L, 1L, "散步提醒", "下午四点到楼下散步二十分钟。", "HEALTH",
                LocalDateTime.of(2026, 3, 19, 16, 0),
                "FREQ=DAILY;BYHOUR=16;BYMINUTE=0", "VOICE", "ACTIVE",
                "每天下午四点提醒我出去走走", "每天 16:00",
                null,
                LocalDateTime.of(2026, 3, 19, 16, 0)));
    }

    public List<ReminderTask> findByUserId(Long userId) {
        List<ReminderTask> result = new ArrayList<ReminderTask>();
        for (ReminderTask reminder : reminders) {
            if (userId.equals(reminder.getUserId())) {
                result.add(reminder);
            }
        }
        result.sort(Comparator.comparing(ReminderTask::getRemindAt));
        return result;
    }

    public ReminderTask save(ReminderTask reminderTask) {
        reminderTask.setId(idGenerator.incrementAndGet());
        reminders.add(reminderTask);
        return reminderTask;
    }
}
