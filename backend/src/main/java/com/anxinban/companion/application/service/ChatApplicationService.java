package com.anxinban.companion.application.service;

import com.anxinban.companion.domain.chat.model.ChatSession;
import com.anxinban.companion.domain.chat.model.ChatSummary;
import com.anxinban.companion.infrastructure.repository.ChatRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ChatApplicationService {

    private final ChatRepository chatRepository;

    public ChatApplicationService(ChatRepository chatRepository) {
        this.chatRepository = chatRepository;
    }

    public List<ChatSummary> listSummaries(Long userId) {
        return chatRepository.findSummariesByUserId(userId);
    }

    public ChatSession createSession(Long userId, String channel) {
        ChatSession session = new ChatSession();
        session.setUserId(userId);
        session.setSessionNo("CHAT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        session.setChannel(channel == null ? "VOICE" : channel);
        session.setStartedAt(LocalDateTime.now());
        session.setLastMessageAt(LocalDateTime.now());
        session.setSummaryStatus("PENDING");
        return chatRepository.saveSession(session);
    }
}
