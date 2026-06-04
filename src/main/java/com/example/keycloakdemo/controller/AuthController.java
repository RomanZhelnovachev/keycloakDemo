package com.example.keycloakdemo.controller;

import com.example.keycloakdemo.dto.RegisterRequest;
import com.example.keycloakdemo.service.KeycloakAdminService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final KeycloakAdminService service;

    public AuthController(KeycloakAdminService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        service.createUser(request);
        return "User created in Keycloak";
    }
}
