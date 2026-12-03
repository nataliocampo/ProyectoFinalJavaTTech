package com.example.proyectottech_nataliocampo.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "clase")
@JsonSubTypes({
        @JsonSubTypes.Type(value = ProductoIndumentaria.class, name = "indumentaria"),
        @JsonSubTypes.Type(value = ProductoTemporada.class, name = "temporada")
})
public abstract class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    @NotBlank(message = "El tipo es obligatorio")
    private String tipo;
    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;
    @Positive(message = "El precio debe ser mayor a 0")
    private double precio;

    @ManyToOne
    @JoinColumn(name = "categoria_codigo")
    private Categoria categoria;

    public Producto() {
    }

    public Producto(String tipo, String modelo, double precio, Categoria categoria) {
        this.tipo = tipo;
        this.modelo = modelo;
        this.precio = precio;
        this.categoria = categoria;
    }

    public Integer getCodigo() {
        return this.codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public Categoria getCategoria() {
        return this.categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getModelo() {
        return this.modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Producto{codigo=" + codigo +
                ", tipo='" + tipo + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precio=" + precio +
                ", categoria=" + categoria + '}';
    }
}
