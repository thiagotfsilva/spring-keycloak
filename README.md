# Projeto: Autenticação com Keycloak

Este projeto é uma API REST desenvolvida em Java com Spring Boot, que realiza autenticação de usuários utilizando o Keycloak.

## Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Maven
- Keycloak

## Descrição

A API expõe uma rota para autenticação de usuários. Ao receber as credenciais, ela faz uma requisição ao Keycloak para obter o token de acesso.

## Rota de Autenticação

- **POST** `/api/v1/auth`

### Corpo da Requisição

```json
{
  "clientId": "nome-do-cliente",
  "username": "usuario",
  "password": "senha",
  "grantType": "password"
}