package com.websocketapp.controller;

import com.websocketapp.model.Greeting;
import com.websocketapp.model.HelloMessage;
import com.websocketapp.util.GreetingWebSocketSender;
import lombok.AllArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.util.HtmlUtils;

import java.security.Principal;

@Controller
@Validated
@AllArgsConstructor
public class GreetingController {

    private final GreetingWebSocketSender greetingWebSocketSender;

    @MessageMapping("/hello")
    public void greeting(Principal principal, HelloMessage message) throws Exception {
        String userId = principal.getName();
        Thread.sleep(1000);
        var greeting = new Greeting("Hello, " + HtmlUtils.htmlEscape(message.getName()) + "!");
        greetingWebSocketSender.sendToUser(userId, greeting);
    }

}
