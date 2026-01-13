package com.example.Tinder.dto.request;

import lombok.Getter;

@Getter
public class ConversationMessageRequest {
    private Long conversationId;
    private String message;
}
