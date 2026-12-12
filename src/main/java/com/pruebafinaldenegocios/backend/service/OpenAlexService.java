package com.pruebafinaldenegocios.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OpenAlexService {

    private final RestClient restClient;

    public OpenAlexService() {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.openalex.org")
                .build();
    }

    public String buscarTrabajo(String titulo) {

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/works")
                        .queryParam("search", titulo)
                        .queryParam("per-page", 5)
                        .build())
                .retrieve()
                .body(String.class);
    }
}