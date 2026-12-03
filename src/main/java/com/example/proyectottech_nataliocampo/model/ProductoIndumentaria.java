package com.example.proyectottech_nataliocampo.model;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

@Entity

public class ProductoIndumentaria extends Producto {

    @NotBlank(message = "El talle es obligatorio")
    private String talle;
    @NotBlank(message = "El material es obligatorio")
    private String material;


    public String getTalle() {
        return talle;
    }


    public void setTalle(String talle) {
        this.talle = talle;
    }


    public String getMaterial() {
        return material;
    }


    public void setMaterial(String material) {
        this.material = material;
    }
    public ProductoIndumentaria() {
    }

    public ProductoIndumentaria(String tipo, String modelo, double precio, String talle, String material, Categoria categoria) {
        super(tipo, modelo, precio, categoria);
        this.talle = talle;
        this.material = material;
    }
}
