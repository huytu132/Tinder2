package com.example.Tinder.service;

import com.example.Tinder.dto.request.SwipeRequest;
import com.example.Tinder.dto.response.SwipeResponse;
import com.example.Tinder.entity.Swipe;
import com.example.Tinder.mapper.SwipeMapper;
import com.example.Tinder.repository.SwipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SwipeService {
    private final SwipeRepository swipeRepository;
    private final SwipeMapper swipeMapper;
    private final MatchService matchService;

    public SwipeResponse swipe(SwipeRequest request){
        Swipe swipes = Swipe.builder()
                .fromUserId(request.getFromUserId())
                .toUserId(request.getToUserId())
                .liked(request.isLiked())
                .build();

        Swipe savedSwipe = swipeRepository.save(swipes);
        SwipeResponse response = swipeMapper.toResponse(savedSwipe);

        if (request.isLiked()) {
            if (swipeRepository.existsByToUserIdAndFromUserIdAndLiked(
                    request.getFromUserId(),
                    request.getToUserId(),
                    true)) {
                matchService.createMatch(request.getFromUserId(), request.getToUserId());
                response.setMatched(true);
            }
        }else {
            response.setMatched(false);
        }

        return response;
    }

    public List<SwipeResponse> getAllSwipes(){
        List<Swipe> swipes = swipeRepository.findAll();
        return swipes.stream()
                .map(swipeMapper::toResponse)
                .toList();
    }
}
