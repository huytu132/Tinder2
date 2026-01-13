package com.example.Tinder.service;

import com.example.Tinder.dto.request.ConversationMessageRequest;
import com.example.Tinder.dto.response.ConversationMessageResponse;
import com.example.Tinder.entity.Conversation;
import com.example.Tinder.entity.ConversationMessage;
import com.example.Tinder.mapper.ConversationMessageMapper;
import com.example.Tinder.repository.ConversationMessageRepository;
import com.example.Tinder.repository.ConversationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ConversationMessageService {
    private final ConversationMessageRepository conversationMessageRepository;
    private final ConversationMessageMapper conversationMessageMapper;
    private final SimpMessagingTemplate messagingTemplate;
    private final ConversationRepository conversationRepository;

    public List<ConversationMessageResponse> getMessagesByConversationId(Long conversationId){
        List<ConversationMessage> messages = conversationMessageRepository.findByConversationId(conversationId);
        return messages.stream()
                .map(conversationMessageMapper::toResponse)
                .toList();
    }

    public ConversationMessageResponse sendMessage(ConversationMessageRequest request, Long senderId){
        Conversation conversation = conversationRepository.findById(request.getConversationId())
                .orElseThrow(() -> new IllegalArgumentException("Conversation not found"));

        if (!Objects.equals(senderId, conversation.getUserId1()) && !Objects.equals(senderId, conversation.getUserId2())){
            throw new IllegalArgumentException("User is not part of this conversation");
        }

        ConversationMessage message = conversationMessageMapper.toEntity(request);
        message.setSenderId(senderId);
        ConversationMessage savedMessage = conversationMessageRepository.save(message);
        ConversationMessageResponse response = conversationMessageMapper.toResponse(savedMessage);

//        messagingTemplate.convertAndSend(
//                "/topic/conversations/" + request.getConversationId(),
//                response
//        );

        messagingTemplate.convertAndSend(
                "/topic/greetings",
                response
        );

        return response;
    }
}
