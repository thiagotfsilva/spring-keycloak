package br.com.app.app_auth_keycloak.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("product")
public class ProductController {
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String create() {
        return "Crianco";
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public String list() {
        return "listando";
    }
}
