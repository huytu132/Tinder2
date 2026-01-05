package com.example.Tinder.service;

import com.example.Tinder.dto.response.MatchResponse;
import com.example.Tinder.entity.Match;
import com.example.Tinder.mapper.MatchMapper;
import com.example.Tinder.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MatchService {
    private final MatchRepository matchRepository;
    private final MatchMapper matchMapper;

    public MatchResponse createMatch(Long userId1, Long userId2) {
        if (matchRepository.existsByUserId1AndUserId2(userId1, userId2) ||
            matchRepository.existsByUserId1AndUserId2(userId2, userId1)) {
            throw new IllegalArgumentException("Match already exists between these users.");
        }
        // Logic to create and save a match between userId1 and userId2
        // This is a placeholder implementation
        Match match = Match.builder()
                .userId1(userId1)
                .userId2(userId2)
                .build();
        Match savedMatch = matchRepository.save(match);
        return matchMapper.toResponse(savedMatch);
    }
}
