package com.example.Tinder.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MatchResponse {
    private Long matchId;
    private Long userId1;
    private Long userId2;
    private LocalDateTime createdAt;
    private String conversationMessage;
}
