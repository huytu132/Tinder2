package com.example.Tinder.mapper;

import com.example.Tinder.dto.request.UserCreationRequest;
import com.example.Tinder.dto.response.UserResponse;
import com.example.Tinder.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserCreationRequest request){
        return User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password_hash(request.getPassword())
                .build();
    }

    public UserResponse toResponse(User user){
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .roles(user.getRoles())
                .build();
    }
}
