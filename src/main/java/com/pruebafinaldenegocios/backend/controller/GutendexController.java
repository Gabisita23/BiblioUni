package com.pruebafinaldenegocios.backend.controller;

import com.pruebafinaldenegocios.backend.service.GutendexService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/external/gutendex")
@CrossOrigin(origins = "*")
@Tag(
        name = "Gutendex",
        description = "Integración con Gutendex para búsqueda de libros de dominio público"
)
public class GutendexController {

    private final GutendexService gutendexService;

    public GutendexController(GutendexService gutendexService) {
        this.gutendexService = gutendexService;
    }

    @GetMapping("/buscar")
    public String buscarLibro(@RequestParam String titulo) {
        return gutendexService.buscarLibro(titulo);
    }
}