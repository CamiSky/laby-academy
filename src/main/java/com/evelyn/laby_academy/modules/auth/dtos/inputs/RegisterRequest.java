package com.evelyn.laby_academy.modules.auth.dtos.inputs;

import com.evelyn.laby_academy.modules.user.enums.RoleEnum;
import com.evelyn.laby_academy.shared.annotations.enums.ValidEnum;
import jakarta.validation.constraints.*;

public class RegisterRequest {

    @NotNull
    @Size(min = 3, max = 50)
    private String name;

    @NotBlank
    @Size(min = 3, max = 10)
    private String username;

    @NotBlank
    @Email
    private String email;

    @NotNull
    private String password;

    @NotNull
    @ValidEnum(enumClass = RoleEnum.class)
    private String role;

    public @NotNull @Size(min = 3, max = 50) String getName() {
        return name;
    }

    public @NotBlank @Size(min = 3, max = 10) String getUsername() {
        return username;
    }

    public @NotBlank @Email String getEmail() {
        return email;
    }

    public @NotNull String getPassword() {
        return password;
    }

    public @NotNull String getRole() {
        return role;
    }
}
