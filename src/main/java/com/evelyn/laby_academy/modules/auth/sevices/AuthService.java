package com.evelyn.laby_academy.modules.auth.sevices;

import com.evelyn.laby_academy.modules.auth.dtos.inputs.LoginRequest;
import com.evelyn.laby_academy.modules.auth.dtos.inputs.RegisterRequest;
import com.evelyn.laby_academy.modules.auth.dtos.outputs.AuthResponse;
import com.evelyn.laby_academy.modules.auth.dtos.outputs.RegisterResponse;
import com.evelyn.laby_academy.modules.auth.interfaces.TokenService;
import com.evelyn.laby_academy.modules.user.entities.UserEntity;
import com.evelyn.laby_academy.modules.user.enums.RoleEnum;
import com.evelyn.laby_academy.modules.user.repositories.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthenticationManager authenticationManager, TokenService tokenService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse login(LoginRequest login) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                login.getUsername(),
                                login.getPassword()
                        )
                );

        UserDetails user = (UserDetails) authentication.getPrincipal();
        String token = tokenService.generateToken(user);

        return new AuthResponse(token);
    }

    public RegisterResponse register (RegisterRequest register) {
        String passwordEncode = passwordEncoder.encode(register.getPassword());
        UserEntity user = new UserEntity();
        user.setName(register.getName());
        user.setUsername(register.getUsername());
        user.setEmail(register.getEmail());
        user.setPassword(passwordEncode);
        user.setRole(RoleEnum.valueOf(register.getRole()));

        UserEntity registerRequest = this.userRepository.save(user);

        return RegisterResponse.fromEntity(user);
    }
}
