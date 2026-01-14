package org.example.systeme_gestion_ega.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.systeme_gestion_ega.Service.JwtService;
import org.example.systeme_gestion_ega.dto.LoginRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService; // Injection du nouveau service

    @PostMapping("/login")
    public Map<String, String> login(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        // On génère le token
        String token = jwtService.generateToken(auth);

        // On renvoie un objet JSON { "token": "..." }
        return Collections.singletonMap("token", token);
    }
}