package com.evelyn.laby_academy.modules.user.entities;

import com.evelyn.laby_academy.modules.user.enums.RoleEnum;
import com.evelyn.laby_academy.core.entities.AuditableEntity;
import jakarta.persistence.*;

@Entity
@Table(name="users")
public class UserEntity extends AuditableEntity {

    private String name;

    @Column(unique = true)
    private String username;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private RoleEnum role;

    private Boolean enabled = true;

    public UserEntity() {}

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public RoleEnum getRole() {
        return role;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(RoleEnum role) {
        this.role = role;
    }
}
