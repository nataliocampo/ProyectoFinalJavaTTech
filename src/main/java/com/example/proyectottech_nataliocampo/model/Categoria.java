package com.example.proyectottech_nataliocampo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    private String descripcion;
    @NotBlank(message = "La clase es obligatoria")
    @Pattern(regexp = "indumentaria|temporada", message = "La clase debe ser indumentaria o temporada")
    private String clase;

    public Categoria() {
    }

    public Categoria(String nombre, String descripcion, String clase) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.clase = clase;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Categoria{" +
                "codigo=" + this.codigo +
                ", nombre='" + this.nombre + '\'' +
                ", descripcion='" + this.descripcion + '\'' +
                ", clase='" + this.clase + '\'' +
                '}';
    }
}
