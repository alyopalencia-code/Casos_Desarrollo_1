package com.camion2.examen12.Repositorio;

import com.camion2.examen12.Entidad.Camion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioCamion extends JpaRepository<Camion, Long> {
}
