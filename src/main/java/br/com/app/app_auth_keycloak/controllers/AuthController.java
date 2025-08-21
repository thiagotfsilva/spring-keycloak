package br.com.app.app_auth_keycloak.controllers;

import br.com.app.app_auth_keycloak.dtos.CreateUserDto;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


@RequestMapping("api/v1/auth")
@RestController
public class AuthController {

    @PostMapping
    public ResponseEntity<String> login(@RequestBody CreateUserDto userDto) {
          String url = "http://localhost:8080/realms/begginer/protocol/openid-connect/token";
          HttpHeaders headers = new HttpHeaders();
       RestTemplate rt = new RestTemplate();
       headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

       MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
       formData.add("client_id", userDto.clientId());
       formData.add("username", userDto.username());
       formData.add("password", userDto.password());
       formData.add("grant_type", userDto.grantType());

       var entity = new HttpEntity<MultiValueMap<String, String>>(formData, headers);

        return rt.postForEntity(url, entity, String.class);
    }
}
