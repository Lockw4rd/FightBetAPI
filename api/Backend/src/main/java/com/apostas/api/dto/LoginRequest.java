package com.apostas.api.dto;

public record LoginRequest(
        String email,
        String senha
) {
}

