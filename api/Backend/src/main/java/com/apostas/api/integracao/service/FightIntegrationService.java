package com.apostas.api.integracao.service;

import com.apostas.api.integracao.client.FightApiClient;
import com.apostas.api.integracao.dto.FightEventResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FightIntegrationService {

    private final FightApiClient client;

    public List<FightEventResponse> listarEventosExternos() {
        return client.buscarEventos();
    }
}


