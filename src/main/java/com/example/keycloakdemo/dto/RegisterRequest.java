package com.example.keycloakdemo.dto;

import com.example.keycloakdemo.model.RoleType;

public record RegisterRequest(
        String username,
        String password,
        String email,
        RoleType role
) {
}
