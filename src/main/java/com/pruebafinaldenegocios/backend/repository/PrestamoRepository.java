package com.pruebafinaldenegocios.backend.repository;

import com.pruebafinaldenegocios.backend.entity.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
}