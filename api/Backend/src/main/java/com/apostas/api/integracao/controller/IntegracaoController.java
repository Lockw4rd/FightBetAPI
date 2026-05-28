package com.apostas.api.integracao.controller;

import com.apostas.api.integracao.dto.FightEventResponse;
import com.apostas.api.integracao.service.FightIntegrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/integracoes")
@RequiredArgsConstructor
public class IntegracaoController {

    private final FightIntegrationService service;

    @GetMapping("/eventos")
    public List<FightEventResponse> eventos() {
        return service.listarEventosExternos();
    }
}

