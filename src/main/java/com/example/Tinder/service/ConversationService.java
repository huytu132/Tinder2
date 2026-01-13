package com.example.Tinder.service;

import com.example.Tinder.entity.Conversation;
import com.example.Tinder.entity.Match;
import com.example.Tinder.repository.ConversationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConversationService {
    private final ConversationRepository conversationRepository;

    public String createConversation(Long matchId, Long userId1, Long userId2){
        Conversation conversation = Conversation.builder()
                .matchId(matchId)
                .userId1(userId1)
                .userId2(userId2)
                .build();
        conversationRepository.save(conversation);
        return "Conversation created successfully";
    }

    public List<Conversation> getAllConversationsByUserId(Long userId){
        return conversationRepository.findAllByUserId(userId);
    }
}
