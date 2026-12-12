package com.pruebafinaldenegocios.backend.repository;

import com.pruebafinaldenegocios.backend.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    @Query("SELECT l FROM Libro l WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))")
    List<Libro> buscarPorTitulo(@Param("titulo") String titulo);

    @Query("SELECT l FROM Libro l WHERE l.categoria.id = :categoriaId")
    List<Libro> buscarPorCategoria(@Param("categoriaId") Long categoriaId);

    @Query("SELECT l FROM Libro l WHERE l.stock > 0")
    List<Libro> buscarDisponibles();
}