package com.example.Tinder.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
public class ConversationMessageResponse {
    private Long id;
    private Long conversationId;
    private Long senderId;
    private String message;
    private LocalDateTime sentAt;
}
