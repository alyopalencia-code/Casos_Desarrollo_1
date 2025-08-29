package com.camion2.examen12.Entidad;

import jakarta.persistence.*;

@Entity
public class Camion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long Placa;
    private String conductores;


    // Getters y setters

    public Long getId() {
        return id;
    }



    public void setId(Long id) {
        this.id = id;
    }

    public Long getPlaca() {
        return Placa;
    }

    public void setPlaca(Long placa) {
        Placa = placa;
    }

    public String getConductores() {
        return conductores;
    }

    public void setConductores(String conductores) {
        this.conductores = conductores;
    }
}
