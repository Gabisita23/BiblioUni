package com.pruebafinaldenegocios.backend.service;

import com.pruebafinaldenegocios.backend.entity.Resena;
import com.pruebafinaldenegocios.backend.repository.ResenaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResenaService {

    private final ResenaRepository resenaRepository;

    public ResenaService(ResenaRepository resenaRepository) {
        this.resenaRepository = resenaRepository;
    }

    public List<Resena> listarTodos() {
        return resenaRepository.findAll();
    }

    public Resena buscarPorId(String id) {
        System.out.println("Buscando reseña con ID: " + id);

        //return resenaRepository.buscarPorIdMongo(id).orElse(null);
        return resenaRepository.findById(id).orElse(null);
    }

    public Resena guardar(Resena resena) {
        return resenaRepository.save(resena);
    }

    public void eliminar(String id) {
        resenaRepository.deleteById(id);
    }
}