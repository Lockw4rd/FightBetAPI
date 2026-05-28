package com.apostas.api.integracao.client;

import com.apostas.api.integracao.dto.FightEventResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FightApiClient {

    private final WebClient webClient;

    @Value("${fight.api.url}")
    private String apiUrl;

    public List<FightEventResponse> buscarEventos() {

        return webClient
                .get()
                .uri(apiUrl + "/events")
                .retrieve()
                .bodyToFlux(FightEventResponse.class)
                .collectList()
                .block();
    }
}


