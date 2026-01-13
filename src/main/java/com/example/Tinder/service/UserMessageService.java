package com.example.Tinder.service;

import com.example.Tinder.repository.UserMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserMessageService {
    private final UserMessageRepository userMessageRepository;
}
