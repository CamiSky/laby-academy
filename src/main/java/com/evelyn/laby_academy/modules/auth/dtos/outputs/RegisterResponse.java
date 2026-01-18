package com.evelyn.laby_academy.modules.auth.dtos.outputs;

import com.evelyn.laby_academy.modules.user.entities.UserEntity;
import com.evelyn.laby_academy.modules.user.enums.RoleEnum;

import java.time.Instant;
import java.util.UUID;

public class RegisterResponse {
    private UUID id;
    private String name;
    private String username;
    private String email;
    private RoleEnum role;
    private Boolean enabled;
    private Instant createdAt;
    private Instant updatedAt;
    private String createdBy;
    private String updatedBy;

    public RegisterResponse(UUID id, String name, String username, String email, RoleEnum role, Boolean enabled, Instant createdAt, Instant updatedAt, String createdBy, String updatedBy) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.email = email;
        this.role = role;
        this.enabled = enabled;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public RoleEnum getRole() {
        return role;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public static RegisterResponse fromEntity(UserEntity user) {
        return new RegisterResponse(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getEnabled(),
                user.getCreatedAt(),
                user.getUpdatedAt(),
                user.getCreatedBy(),
                user.getUpdatedBy()
        );
    }
}
