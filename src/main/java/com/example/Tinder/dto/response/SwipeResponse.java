package com.example.Tinder.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class SwipeResponse {
    private Long fromUserId;
    private Long toUserId;
    private boolean liked;
    private boolean matched;
}
