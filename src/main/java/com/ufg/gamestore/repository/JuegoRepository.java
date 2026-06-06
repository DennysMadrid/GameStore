package com.ufg.gamestore.repository;

import com.ufg.gamestore.model.Juego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para Juego.
 * JpaRepository provee: save(), findById(), findAll(), deleteById(), etc.
 * Spring genera la implementacion automaticamente en tiempo de ejecucion.
 */
@Repository
public interface JuegoRepository extends JpaRepository<Juego, Long> {
}
