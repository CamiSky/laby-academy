package com.evelyn.laby_academy.config.security;

import com.evelyn.laby_academy.config.properties.JwtProperties;
import io.jsonwebtoken.security.Keys;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.charset.StandardCharsets;
import java.security.Key;

@Configuration
public class JwtKeyConfig {
    private final JwtProperties jwtProperties;

    public JwtKeyConfig(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
    }

    // Bean com valor de uma SecretKey disponivel por toda aplicação
    // Obs.: JWT trabalha com bytes, não string por isso a conversão
    @Bean
    public Key jwtSigngKey() {
        return Keys.hmacShaKeyFor(
                jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8)
        );
    }
}
