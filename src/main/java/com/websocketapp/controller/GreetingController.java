package com.websocketapp.controller;

import com.websocketapp.model.Greeting;
import com.websocketapp.model.HelloMessage;
import com.websocketapp.util.GreetingWebSocketSender;
import lombok.AllArgsConstructor;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessageType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.util.HtmlUtils;

import java.net.InetAddress;

@Controller
@Validated
@AllArgsConstructor
public class GreetingController {

    private final GreetingWebSocketSender  greetingWebSocketSender;

    @MessageMapping("/hello")
    public void greeting(@Header("simpSessionId") String sessionId, HelloMessage message) throws Exception {
        Thread.sleep(1000);
        var greeting =  new Greeting("Hello, " + HtmlUtils.htmlEscape(message.getName()) + "!");
        greetingWebSocketSender.sendToUser(sessionId, greeting);
    }

}
