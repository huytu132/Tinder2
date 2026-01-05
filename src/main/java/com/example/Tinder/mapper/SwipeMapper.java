package com.example.Tinder.mapper;

import com.example.Tinder.dto.request.SwipeRequest;
import com.example.Tinder.dto.response.SwipeResponse;
import com.example.Tinder.entity.Swipe;
import org.springframework.stereotype.Component;

@Component
public class SwipeMapper {
    public Swipe toEntity(SwipeRequest request){
        return Swipe.builder()
                .fromUserId(request.getFromUserId())
                .toUserId(request.getToUserId())
                .liked(request.isLiked())
                .build();
    }

    public SwipeResponse toResponse(Swipe swipe){
        return SwipeResponse.builder()
                .fromUserId(swipe.getFromUserId())
                .toUserId(swipe.getToUserId())
                .liked(swipe.getLiked())
                .build();
    }
}
