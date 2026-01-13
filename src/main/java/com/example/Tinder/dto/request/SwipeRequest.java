package com.example.Tinder.dto.request;

import lombok.Getter;

@Getter
public class SwipeRequest {
    private Long toUserId;
    private boolean liked;
}
