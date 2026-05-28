package com.apostas.api.controller;

import com.apostas.api.dto.LoginRequest;
import com.apostas.api.dto.LoginResponse;
import com.apostas.api.entity.Apostador;
import com.apostas.api.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/registro")
    public LoginResponse registrar(@RequestBody Apostador apostador) {

        String token = service.registrar(apostador);

        return new LoginResponse(token);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        String token = service.login(request);

        return new LoginResponse(token);
    }
}
