package com.example.Tinder.mapper;

import com.example.Tinder.dto.response.MatchResponse;
import com.example.Tinder.entity.Match;
import org.springframework.stereotype.Component;

@Component
public class MatchMapper {
    public MatchResponse toResponse(Match match) {
        return MatchResponse.builder()
                .matchId(match.getId())
                .userId1(match.getUserId1())
                .userId2(match.getUserId2())
                .createdAt(match.getCreatedAt())
                .build();
    }
}
