package com.evelyn.laby_academy.modules.auth.filters;

import com.evelyn.laby_academy.modules.auth.interfaces.TokenService;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {
    private final TokenService tokenService;
    private final UserDetailsService userDetailsService;

    public JwtFilter (TokenService tokenService, UserDetailsService userDetailsService){
        this.tokenService = tokenService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization"); // Extrai o header Authorization

        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response); //Possibilita seguir com a request
            return;
        }
        try {
            String token = authHeader.substring(7); // Extrai o token limpo sem "Bearer "
            String username = tokenService.extractUsername(token);

            if(username != null &&
                    SecurityContextHolder.getContext().getAuthentication() == null) { // Se o user ainda não estiver autenticado
                UserDetails user = userDetailsService.loadUserByUsername(username);

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                user,
                                null,
                                user.getAuthorities()); // Cria o Authentication para o Spring Security

                SecurityContextHolder.getContext().setAuthentication(auth); // Caso tudo certo vai setar o user como autenticado
            }

            filterChain.doFilter(request, response); // Vai seguir a request
        } catch (ExpiredJwtException error) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }
}
