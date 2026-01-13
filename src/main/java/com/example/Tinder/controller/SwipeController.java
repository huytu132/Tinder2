package com.example.Tinder.controller;

import com.example.Tinder.dto.request.SwipeRequest;
import com.example.Tinder.dto.response.SwipeResponse;
import com.example.Tinder.service.SwipeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/swipes")
@Tag(name = "Swipe Controller", description = "APIs for managing user swipes")
public class SwipeController {
    private final SwipeService swipeService;

    @PostMapping
    @Operation(summary = "Create swipe", description = "Create a new swipe action")
    public ResponseEntity<SwipeResponse> createSwipe(@RequestBody SwipeRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long fromUserId = Long.parseLong(authentication.getName());
        SwipeResponse response = swipeService.swipe(fromUserId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get all swipes")
    public ResponseEntity<List<SwipeResponse>> getAllSwipes() {
        List<SwipeResponse> responses = swipeService.getAllSwipes();
        return ResponseEntity.ok(responses);
    }
}
