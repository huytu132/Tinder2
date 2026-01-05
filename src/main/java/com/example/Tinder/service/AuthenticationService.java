package com.example.Tinder.service;

import com.example.Tinder.dto.request.LoginRequest;
import com.example.Tinder.dto.request.UserCreationRequest;
import com.example.Tinder.dto.response.AuthenticationResponse;
import com.example.Tinder.dto.response.UserResponse;
import com.example.Tinder.entity.User;
import com.example.Tinder.repository.UserRepository;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${jwt.signerKey}")
    private String SIGNER_KEY;

    public UserResponse register(UserCreationRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User newUser = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password_hash(passwordEncoder.encode(request.getPassword()))
                .build();
        User savedUser = userRepository.save(newUser);
        return UserResponse.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .build();
    }

    public AuthenticationResponse login(LoginRequest request){
        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

        boolean authenticated = passwordEncoder.matches(request.getPassword(), user.getPassword_hash());
        if (!authenticated){
            throw new IllegalArgumentException("Invalid username or password");
        }
        var accessToken = generateToken(user);
        AuthenticationResponse authenticationResponse = AuthenticationResponse
                .builder()
                .accessToken(accessToken)
                .build();
        return authenticationResponse;
    }

    public String generateToken(User user){
        JWSHeader jwsHeader = new JWSHeader(JWSAlgorithm.HS512);
        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .issuer("com.example.Tinder")
                .issueTime(new Date())
                .expirationTime(new Date(Instant.now().plus(1, ChronoUnit.HOURS).toEpochMilli()))
                .claim("scope", buildScope(user))
                .build();

        Payload payload = new Payload(claimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(jwsHeader, payload);

        try {
            jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));
            return jwsObject.serialize();
        }catch (JOSEException e){
            throw new RuntimeException("Error while generating token", e);
        }
    }

    public String buildScope(User user){
        return "ADMIN";
    }
}
