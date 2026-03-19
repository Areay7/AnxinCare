package com.anxinban.companion.infrastructure.repository;

import com.anxinban.companion.domain.chat.model.ChatSession;
import com.anxinban.companion.domain.chat.model.ChatSummary;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ChatRepository {

    private final AtomicLong sessionIdGenerator = new AtomicLong(1L);
    private final CopyOnWriteArrayList<ChatSession> sessions = new CopyOnWriteArrayList<ChatSession>();
    private final CopyOnWriteArrayList<ChatSummary> summaries = new CopyOnWriteArrayList<ChatSummary>();

    public ChatRepository() {
        sessions.add(new ChatSession(
                1L,
                1L,
                "CHAT202603190001",
                "VOICE",
                LocalDateTime.of(2026, 3, 19, 8, 0),
                LocalDateTime.of(2026, 3, 19, 8, 10),
                LocalDateTime.of(2026, 3, 19, 8, 10),
                "DONE"
        ));
        summaries.add(new ChatSummary(
                1L,
                1L,
                1L,
                LocalDate.of(2026, 3, 19),
                "用户表示昨晚睡眠一般，已提醒其早餐后测量血压并按时服药。",
                "平稳",
                "NORMAL",
                "上午十点再次问候并确认服药情况"
        ));
    }

    public List<ChatSummary> findSummariesByUserId(Long userId) {
        List<ChatSummary> result = new ArrayList<ChatSummary>();
        for (ChatSummary summary : summaries) {
            if (userId.equals(summary.getUserId())) {
                result.add(summary);
            }
        }
        result.sort(Comparator.comparing(ChatSummary::getSummaryDate).reversed());
        return result;
    }

    public ChatSession saveSession(ChatSession session) {
        session.setId(sessionIdGenerator.incrementAndGet());
        sessions.add(session);
        return session;
    }
}
