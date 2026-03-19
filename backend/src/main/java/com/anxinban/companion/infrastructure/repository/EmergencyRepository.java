package com.anxinban.companion.infrastructure.repository;

import com.anxinban.companion.domain.emergency.model.EmergencyEvent;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EmergencyRepository {

    private final AtomicLong idGenerator = new AtomicLong(1L);
    private final CopyOnWriteArrayList<EmergencyEvent> events = new CopyOnWriteArrayList<EmergencyEvent>();

    public EmergencyRepository() {
        events.add(new EmergencyEvent(
                1L,
                1L,
                "EMG202603190001",
                "VOICE",
                "我现在有点胸闷，想坐一下。",
                "WARNING",
                "WARNING",
                new BigDecimal("82.50"),
                "FOLLOWING_UP",
                "请先坐下深呼吸，如果加重我会立刻联系家属。",
                LocalDateTime.of(2026, 3, 19, 9, 20),
                null
        ));
    }

    public List<EmergencyEvent> findByUserId(Long userId) {
        List<EmergencyEvent> result = new ArrayList<EmergencyEvent>();
        for (EmergencyEvent event : events) {
            if (userId.equals(event.getUserId())) {
                result.add(event);
            }
        }
        result.sort(Comparator.comparing(EmergencyEvent::getEventTime).reversed());
        return result;
    }

    public EmergencyEvent save(EmergencyEvent event) {
        event.setId(idGenerator.incrementAndGet());
        events.add(event);
        return event;
    }
}
