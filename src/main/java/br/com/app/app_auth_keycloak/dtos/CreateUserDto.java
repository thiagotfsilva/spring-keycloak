package br.com.app.app_auth_keycloak.dtos;

public record CreateUserDto(
        String password,
        String clientId,
        String grantType,
        String username,
        String email
) {

}