package com.websocketapp.util;

import com.websocketapp.model.Greeting;
import lombok.AllArgsConstructor;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessageType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class GreetingWebSocketSender {

    private static final String DESTINATION_TOPIC = "/topic/greetings";

    private final SimpMessagingTemplate messagingTemplate;

    public void sendToUser(String sessionId, Greeting payload) {
        messagingTemplate.convertAndSendToUser(sessionId, DESTINATION_TOPIC, payload, createHeaders(sessionId));
    }

    private MessageHeaders createHeaders(String sessionId) {
        SimpMessageHeaderAccessor headerAccessor = SimpMessageHeaderAccessor.create(SimpMessageType.MESSAGE);
        headerAccessor.setSessionId(sessionId);
        headerAccessor.setLeaveMutable(true);
        return headerAccessor.getMessageHeaders();
    }
}
