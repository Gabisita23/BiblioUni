package com.pruebafinaldenegocios.backend.controller;

import com.pruebafinaldenegocios.backend.service.OpenAlexService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/external/openalex")
@CrossOrigin(origins = "*")
@Tag(
        name = "OpenAlex",
        description = "Integración con OpenAlex para búsqueda de trabajos académicos"
)
public class OpenAlexController {

    private final OpenAlexService openAlexService;

    public OpenAlexController(OpenAlexService openAlexService) {
        this.openAlexService = openAlexService;
    }

    @GetMapping("/buscar")
    public String buscarTrabajo(@RequestParam String titulo) {
        return openAlexService.buscarTrabajo(titulo);
    }
}