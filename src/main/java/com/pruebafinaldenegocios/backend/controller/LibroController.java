package com.pruebafinaldenegocios.backend.controller;

import com.pruebafinaldenegocios.backend.entity.Libro;
import com.pruebafinaldenegocios.backend.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
//@CrossOrigin(origins = "*")
@Tag(name = "Libros", description = "Gestión de libros de la biblioteca")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // Listar todos los libros
    @GetMapping
    public List<Libro> listarTodos() {
        return libroService.listarTodos();
    }

    // Buscar libro por ID
    @GetMapping("/{id}")
    public ResponseEntity<Libro> buscarPorId(@PathVariable Long id) {
        return libroService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Registrar un libro
    @PostMapping
    public ResponseEntity<Libro> guardar(@Valid @RequestBody Libro libro) {
        return ResponseEntity.ok(libroService.guardar(libro));
    }

    // Actualizar un libro
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Libro libro) {

        return libroService.buscarPorId(id)
                .map(libroExistente -> {
                    libro.setId(id);
                    return ResponseEntity.ok(libroService.guardar(libro));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public List<Libro> buscarPorTitulo(@RequestParam String titulo) {
        return libroService.buscarPorTitulo(titulo);
    }

    @GetMapping("/categoria/{categoriaId}")
    public List<Libro> buscarPorCategoria(@PathVariable Long categoriaId) {
        return libroService.buscarPorCategoria(categoriaId);
    }

    @GetMapping("/disponibles")
    public List<Libro> buscarDisponibles() {
        return libroService.buscarDisponibles();
    }

    // Eliminar un libro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (libroService.buscarPorId(id).isPresent()) {
            libroService.eliminar(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}