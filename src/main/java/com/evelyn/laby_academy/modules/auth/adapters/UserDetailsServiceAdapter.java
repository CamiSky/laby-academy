package com.evelyn.laby_academy.modules.auth.adapters;

import com.evelyn.laby_academy.modules.user.adapters.UserDetailsAdapter;
import com.evelyn.laby_academy.modules.user.entities.UserEntity;
import com.evelyn.laby_academy.modules.user.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class UserDetailsServiceAdapter implements UserDetailsService {
    private final UserRepository repository;

    public UserDetailsServiceAdapter(UserRepository repository){
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new UserDetailsAdapter(user);
    }
}
