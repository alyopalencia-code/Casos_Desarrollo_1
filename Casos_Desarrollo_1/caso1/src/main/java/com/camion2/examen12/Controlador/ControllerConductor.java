package com.camion2.examen12.Controlador;

import com.camion2.examen12.Entidad.Conductor;
import com.camion2.examen12.Repositorio.RepositorioConductor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController

public class ControllerConductor {

    @Autowired
    private RepositorioConductor conductorRepository;

    @PostMapping
    public Conductor crearConductor(@RequestBody Conductor conductor) {
        return conductorRepository.save(conductor);
    }

    @GetMapping
    public List<Conductor> listarConductores() {
        return conductorRepository.findAll();
    }
}
