package com.websocketapp.util;

import com.websocketapp.model.Greeting;
import lombok.AllArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class GreetingWebSocketSender {

    private static final String DESTINATION_TOPIC = "/topic/greetings";

    private final SimpMessagingTemplate messagingTemplate;

    public void sendToUser(String id, Greeting payload) {
        messagingTemplate.convertAndSendToUser(id, DESTINATION_TOPIC, payload);
    }
}
