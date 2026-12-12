package com.pruebafinaldenegocios.backend.controller;

import com.pruebafinaldenegocios.backend.service.OpenLibraryService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/external/openlibrary")
@CrossOrigin(origins = "*")
@Tag(name = "Open Library", description = "Integración con Open Library para búsqueda de libros")
public class OpenLibraryController {

    private final OpenLibraryService openLibraryService;

    public OpenLibraryController(OpenLibraryService openLibraryService) {
        this.openLibraryService = openLibraryService;
    }

    @GetMapping("/buscar")
    public String buscarLibro(@RequestParam String titulo) {
        return openLibraryService.buscarLibro(titulo);
    }
}