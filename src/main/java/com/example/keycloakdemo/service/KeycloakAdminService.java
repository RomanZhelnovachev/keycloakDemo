package com.example.keycloakdemo.service;

import com.example.keycloakdemo.dto.RegisterRequest;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;

import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;

import javax.ws.rs.core.Response;
import java.util.List;

@Service
public class KeycloakAdminService {

    private final Keycloak keycloak;

    private final String realm = "my_realm";

    public KeycloakAdminService(Keycloak keycloak) {
        this.keycloak = keycloak;
    }

    public void createUser(RegisterRequest request) {

        UserRepresentation user = new UserRepresentation();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setEnabled(true);
        Response response = keycloak.realm(realm)
                .users()
                .create(user);
        String userId = CreatedResponseUtil.getCreatedId(response);
        CredentialRepresentation password = new CredentialRepresentation();
        password.setTemporary(false);
        password.setType(CredentialRepresentation.PASSWORD);
        password.setValue(request.password());
        keycloak.realm(realm)
                .users()
                .get(userId)
                .resetPassword(password);
        RoleRepresentation role = keycloak.realm(realm)
                .roles()
                .get(request.role().name())
                .toRepresentation();
        keycloak.realm(realm)
                .users()
                .get(userId)
                .roles()
                .realmLevel()
                .add(List.of(role));
    }
}
