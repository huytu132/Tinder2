package com.example.Tinder.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JwtService {
    private final JwtDecoder jwtDecoder;

    public Authentication parse(String token){
        Jwt jwt = jwtDecoder.decode(token);

        String userId = jwt.getSubject();
        List<String> roles = jwt.getClaimAsStringList("scope");

        List<SimpleGrantedAuthority> authorities = roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
                .toList();

        UserDetails pricipal = new User(userId, "", authorities);
        return new UsernamePasswordAuthenticationToken(
                pricipal,
                token,
                authorities
        );
    }
}
