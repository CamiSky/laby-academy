package com.evelyn.laby_academy.modules.user.enums;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public enum RoleEnum {
    // Role -> Agrupador de permissões
    // Authority -> permissão idividual
    ADMIN(List.of("ROLE_ADMIN", "ROLE_STUDENT", "ROLE_USER")),
    STUDENT(List.of("ROLE_STUDENT", "ROLE_USER")),
    USER(List.of("ROLE_USER"));

    private final List<String> authorities;

    RoleEnum(List<String> authorities) {
        this.authorities = authorities;
    }

    // Função que converte as authorities das roles em obj do tipo GrantedAutority
    // para o Spring Security verificar as autorizações
    public List<? extends GrantedAuthority> getAuthorities() {
        return authorities.stream()
                .map(SimpleGrantedAuthority::new)
                .toList();
    }
}
