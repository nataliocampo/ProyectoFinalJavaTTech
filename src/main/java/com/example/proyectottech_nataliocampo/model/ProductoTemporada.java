package com.example.proyectottech_nataliocampo.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;


@Entity
public class ProductoTemporada extends Producto{


    @NotBlank(message = "La temporada es obligatoria")
    private String tipoTemporada;

    public String getTipoTemporada() {
        return tipoTemporada;
    }

    public void setTipoTemporada(String tipoTemporada) {
        this.tipoTemporada = tipoTemporada;
    }

    public ProductoTemporada(String tipo, String modelo, double precio, String tipoTemporada, Categoria categoria) {
        super(tipo, modelo, precio, categoria);
        this.tipoTemporada = tipoTemporada;
    }


    public ProductoTemporada() {
    }
}
