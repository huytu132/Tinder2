package com.example.Tinder.dto.request;

import lombok.Getter;

@Getter
public class SwipeRequest {
    private Long fromUserId;
    private Long toUserId;
    private boolean liked;
}
