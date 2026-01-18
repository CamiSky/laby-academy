package com.evelyn.laby_academy.modules.user.adapters;

import com.evelyn.laby_academy.modules.user.entities.UserEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.UUID;

public class UserDetailsAdapter implements UserDetails {
    //Essa classe adapta UserEntity para que o spring security possa entende-la

    private final UserEntity user;

    public UserDetailsAdapter(UserEntity user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Metodo obrigatorio da interface UserDetails
        // Retorna as authorities do usuário (derivada das roles)

        return user.getRole().getAuthorities();
    }

    // Metodos da interface UserDetails
    // Para que Spring security tenha esses dados na hora da autenticação =====

    @Override
    public String getPassword() {
        return this.user.getPassword();
    }

    @Override
    public String getUsername() {
        return this.user.getUsername();
    }

    @Override
    public boolean isEnabled() {
        return this.user.getEnabled();
    }
    // =========================================================================

    public UUID getId() {
        return this.user.getId();
    }
}
