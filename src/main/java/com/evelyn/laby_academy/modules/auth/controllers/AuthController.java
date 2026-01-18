package com.evelyn.laby_academy.modules.auth.controllers;

import com.evelyn.laby_academy.modules.auth.dtos.inputs.LoginRequest;
import com.evelyn.laby_academy.modules.auth.dtos.inputs.RegisterRequest;
import com.evelyn.laby_academy.modules.auth.dtos.outputs.AuthResponse;
import com.evelyn.laby_academy.modules.auth.dtos.outputs.RegisterResponse;
import com.evelyn.laby_academy.modules.auth.sevices.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody @Valid LoginRequest login
    ) {
        AuthResponse auth = authService.login(login);
        return ResponseEntity.ok(auth);
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register (
            @RequestBody @Valid RegisterRequest registerRequest
    ) {
        RegisterResponse registerResponse = authService.register(registerRequest);
        return ResponseEntity.ok(registerResponse);
    }
}
