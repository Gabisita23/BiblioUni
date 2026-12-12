package com.pruebafinaldenegocios.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GutendexService {

    private final RestClient restClient;

    public GutendexService() {
        this.restClient = RestClient.builder()
                .baseUrl("https://gutendex.com")
                .build();
    }

    public String buscarLibro(String titulo) {

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/books/")
                        .queryParam("search", titulo)
                        .build())
                .retrieve()
                .body(String.class);
    }
}