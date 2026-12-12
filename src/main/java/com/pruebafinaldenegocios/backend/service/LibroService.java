package com.pruebafinaldenegocios.backend.service;

import com.pruebafinaldenegocios.backend.entity.Libro;
import com.pruebafinaldenegocios.backend.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }

    public Optional<Libro> buscarPorId(Long id) {
        return libroRepository.findById(id);
    }

    public Libro guardar(Libro libro) {
        return libroRepository.save(libro);
    }

    public void eliminar(Long id) {
        libroRepository.deleteById(id);
    }

    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.buscarPorTitulo(titulo);
    }

    public List<Libro> buscarPorCategoria(Long categoriaId) {
        return libroRepository.buscarPorCategoria(categoriaId);
    }

    public List<Libro> buscarDisponibles() {
        return libroRepository.buscarDisponibles();
    }
}