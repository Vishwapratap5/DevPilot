package com.learning.devpilot.services;

import com.learning.devpilot.dto.ChatMessageResponse;
import com.learning.devpilot.dto.ChatSessionResponse;
import com.learning.devpilot.dto.CreateChatSessionRequest;
import com.learning.devpilot.entity.ChatSession;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;
import java.util.UUID;

public interface ChatService {
     ChatSessionResponse createSession(UUID userId, CreateChatSessionRequest request);
    List<ChatSessionResponse> listSessions(UUID userId, UUID repositoryId);
    List<ChatMessageResponse> getMessages(UUID userId, UUID sessionId);
    ChatSession requireSession(UUID userId, UUID sessionId);
    SseEmitter streamReply(UUID userId, UUID sessionId, String userContent);


}
