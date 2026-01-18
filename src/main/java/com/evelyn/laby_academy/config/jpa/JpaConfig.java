package com.evelyn.laby_academy.config.jpa;

import com.evelyn.laby_academy.modules.user.adapters.UserDetailsAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

@Configuration
@EnableJpaAuditing
public class JpaConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

            if(auth == null || !auth.isAuthenticated()){
                return Optional.empty();
            }
            Object principal = auth.getPrincipal();

            if (principal instanceof UserDetailsAdapter user) {
                return Optional.of(user.getId().toString());
            }

            return Optional.empty();
        };
    }
}
