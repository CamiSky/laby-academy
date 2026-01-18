package com.evelyn.laby_academy.modules.auth.adapters;

import com.evelyn.laby_academy.config.properties.JwtProperties;
import com.evelyn.laby_academy.modules.auth.interfaces.TokenService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class TokenServiceAdapter implements TokenService {
    private final Key key;
    private final JwtProperties properties;

    public TokenServiceAdapter(JwtProperties properties, Key key) {
        this.key = key;
        this.properties = properties;
    }

    // Essas duas funções tem build Pattern, por conta que a key deve ser configurada antes das execuções
    @Override
    public String generateToken(UserDetails user) {
        return Jwts.builder() // Build pattern para criar o token
                .setSubject(user.getUsername()) // Sub
                .setIssuedAt(new Date()) // Iat
                .setExpiration(new Date(System.currentTimeMillis() + properties.getExpiration())) // Exp
                .signWith(key, SignatureAlgorithm.HS256) // key assina usando o algoritmo HS256
                .compact();
    }

    @Override
    public String extractUsername(String token) {
        return Jwts.parserBuilder() // Build Pattern para parsear Jwt
                .setSigningKey(key) // validar assinatura com essa key
                .build() // Cria o parser
                .parseClaimsJws(token) // valida/decodifica o token
                .getBody() // extrai payload do JWT
                .getSubject(); // extrai sub
    }
}
