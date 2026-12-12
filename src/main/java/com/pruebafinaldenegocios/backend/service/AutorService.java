package com.pruebafinaldenegocios.backend.service;

import com.pruebafinaldenegocios.backend.entity.Autor;
import com.pruebafinaldenegocios.backend.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> listar() {
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Long id) {
        return autorRepository.findById(id).orElse(null);
    }

    public Autor guardar(Autor autor) {
        return autorRepository.save(autor);
    }

    public void eliminar(Long id) {
        autorRepository.deleteById(id);
    }

    public List<Autor> buscarPorNombre(String nombre) {
        return autorRepository.buscarPorNombre(nombre);
    }
}