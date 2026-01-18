package com.evelyn.laby_academy.modules.auth.interfaces;

import org.springframework.security.core.userdetails.UserDetails;

// Interface para definir o mínimo para se trabalhar com JWT
public interface TokenService {
    String generateToken(UserDetails user);

    String extractUsername (String token);
}
