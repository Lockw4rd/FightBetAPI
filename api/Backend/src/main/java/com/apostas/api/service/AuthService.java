package com.apostas.api.service;

import com.apostas.api.dto.LoginRequest;
import com.apostas.api.entity.Apostador;
import com.apostas.api.repository.ApostadorRepository;
import com.apostas.api.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final ApostadorRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public String registrar(Apostador apostador) {

        apostador.setSenha(encoder.encode(apostador.getSenha()));

        repository.save(apostador);

        return jwtService.gerarToken(apostador.getEmail());
    }

    public String login(LoginRequest request) {

        Apostador apostador = repository.findByEmail(request.email())
                .orElseThrow();

        boolean senhaValida = encoder.matches(request.senha(), apostador.getSenha());

        if (!senhaValida) {
            throw new RuntimeException("Senha inválida");
        }

        return jwtService.gerarToken(apostador.getEmail());
    }
}

