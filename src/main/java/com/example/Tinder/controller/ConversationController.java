package com.example.Tinder.controller;

import com.example.Tinder.entity.Conversation;
import com.example.Tinder.service.ConversationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
@Tag(name = "Conversation Controller", description = "APIs for managing conversations")
public class ConversationController {
    private final ConversationService conversationService;

    @GetMapping
    @Operation(summary = "Get all conversations")
    public ResponseEntity<List<Conversation>> getAllConversations() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long userId = Long.parseLong(authentication.getName());
        List<Conversation> conversations = conversationService.getAllConversationsByUserId(userId); // Example userId
        return ResponseEntity.ok(conversations);
    }
}
