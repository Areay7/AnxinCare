package com.anxinban.companion.controller;

import com.anxinban.companion.application.service.ChatApplicationService;
import com.anxinban.companion.common.api.ApiResponse;
import com.anxinban.companion.domain.chat.model.ChatSession;
import com.anxinban.companion.domain.chat.model.ChatSummary;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatApplicationService chatApplicationService;

    public ChatController(ChatApplicationService chatApplicationService) {
        this.chatApplicationService = chatApplicationService;
    }

    @GetMapping("/summaries")
    public ApiResponse<List<ChatSummary>> listSummaries(@RequestParam(defaultValue = "1") Long userId) {
        return ApiResponse.success(chatApplicationService.listSummaries(userId));
    }

    @PostMapping("/sessions")
    public ApiResponse<ChatSession> createSession(@Valid @RequestBody CreateSessionRequest request) {
        return ApiResponse.success("会话已创建",
                chatApplicationService.createSession(request.getUserId(), request.getChannel()));
    }

    public static class CreateSessionRequest {
        @NotNull(message = "userId 不能为空")
        private Long userId;
        private String channel;

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public String getChannel() {
            return channel;
        }

        public void setChannel(String channel) {
            this.channel = channel;
        }
    }
}
