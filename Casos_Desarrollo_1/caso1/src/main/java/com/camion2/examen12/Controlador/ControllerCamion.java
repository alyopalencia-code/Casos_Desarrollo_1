package com.camion2.examen12.Controlador;

import com.camion2.examen12.Entidad.Camion;
import com.camion2.examen12.Repositorio.RepositorioCamion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class ControllerCamion {
    @Autowired
    private RepositorioCamion camionRepository;

    @PostMapping
    public Camion crearCamion(@RequestBody Camion camion) {
        return camionRepository.save(camion);
    }

    @GetMapping
    public List<Camion> listarCamiones() {
        return camionRepository.findAll();
    }

}
