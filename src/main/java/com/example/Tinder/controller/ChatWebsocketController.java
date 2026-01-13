package com.example.Tinder.controller;

import com.example.Tinder.dto.request.ConversationMessageRequest;
import com.example.Tinder.service.ConversationMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatWebsocketController {
    private final ConversationMessageService conversationMessageService;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(ConversationMessageRequest messageRequest, Principal principal) {
//        Long senderId = Long.parseLong(principal.getName());
        conversationMessageService.sendMessage(messageRequest, 1L);
    }

    @MessageMapping("/chat")
    @SendTo("/topic/greetings")
    public String chat(String message){
        log.info("Received message: {}", message);
        return message;
    }
}
