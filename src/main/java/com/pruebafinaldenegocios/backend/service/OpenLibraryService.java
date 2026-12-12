package com.pruebafinaldenegocios.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OpenLibraryService {

    private final RestClient restClient;

    public OpenLibraryService() {
        this.restClient = RestClient.builder()
                .baseUrl("https://openlibrary.org")
                .build();
    }

    public String buscarLibro(String titulo) {

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search.json")
                        .queryParam("title", titulo)
                        .queryParam("limit", 5)
                        .build())
                .retrieve()
                .body(String.class);
    }
}