package com.pruebafinaldenegocios.backend.controller;

import com.pruebafinaldenegocios.backend.entity.Resena;
import com.pruebafinaldenegocios.backend.service.ResenaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/resenas")
@Tag(name = "Reseñas", description = "Gestión de reseñas y calificaciones de libros")
public class ResenaController {

    private final ResenaService resenaService;

    public ResenaController(ResenaService resenaService) {
        this.resenaService = resenaService;
    }


    @GetMapping
    public List<Resena> listarTodos() {
        return resenaService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resena> buscarPorId(@PathVariable String id) {
        Resena resena = resenaService.buscarPorId(id);
        if (resena == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resena);
    }

    @PostMapping
    public Resena guardar(@RequestBody Resena resena) {
        return resenaService.guardar(resena);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        resenaService.eliminar(id);
    }
}