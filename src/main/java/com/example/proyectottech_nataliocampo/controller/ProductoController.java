package com.example.proyectottech_nataliocampo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.proyectottech_nataliocampo.model.Producto;
import com.example.proyectottech_nataliocampo.service.ProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    // el constructor recibe ProductoService
    
    @Autowired 
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // GET /api/productos: lista todos los productos
    @GetMapping
    public List<Producto> listar() {
        return productoService.listar();
    }

    // GET /api/productos/{codigo}: devuelve un producto
    @GetMapping("/{codigo}")
    public Producto buscarPorId(@PathVariable Integer codigo) {
        return productoService.buscarPorId(codigo);
    }

    // POST /api/productos: crea un producto; requiere clase, modelo, precio y categoria.nombre (si la categoría no existe, se crea)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@Valid @RequestBody Producto producto) {
        return productoService.crear(producto);
    }

    // PUT /api/productos/{codigo}: modifica un producto existente
    @PutMapping("/{codigo}")
    public Producto actualizar(@PathVariable Integer codigo, @Valid @RequestBody Producto producto) {
        return productoService.actualizar(codigo, producto);
    }

    // DELETE /api/productos/{codigo}: elimina un producto
    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer codigo) {
        productoService.eliminar(codigo);
    }
}
