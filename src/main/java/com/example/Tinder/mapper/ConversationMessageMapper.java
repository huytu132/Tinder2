package com.example.Tinder.mapper;

import com.example.Tinder.dto.request.ConversationMessageRequest;
import com.example.Tinder.dto.response.ConversationMessageResponse;
import com.example.Tinder.entity.ConversationMessage;
import org.springframework.stereotype.Component;

@Component
public class ConversationMessageMapper {
    public ConversationMessage toEntity(ConversationMessageRequest request){
        return ConversationMessage.builder()
                .conversationId(request.getConversationId())
                .message(request.getMessage())
                .build();
    }

    public ConversationMessageResponse toResponse(ConversationMessage entity){
        return ConversationMessageResponse.builder()
                .id(entity.getId())
                .conversationId(entity.getConversationId())
                .message(entity.getMessage())
                .senderId(entity.getSenderId())
                .sentAt(entity.getSentAt())
                .build();
    }
}
