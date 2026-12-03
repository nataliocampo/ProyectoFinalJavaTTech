package com.example.proyectottech_nataliocampo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.proyectottech_nataliocampo.model.Categoria;
import com.example.proyectottech_nataliocampo.service.CategoriaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    // constructor recibe un CategoriaService
    
    @Autowired 
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // GET /api/categorias: lista todas las categorías
    @GetMapping
    public List<Categoria> listar() {
        return categoriaService.listar();
    }

    // GET /api/categorias/{codigo}: devuelve una categoría
    @GetMapping("/{codigo}")
    public Categoria buscarPorId(@PathVariable Integer codigo) {
        return categoriaService.buscarPorId(codigo);
    }

    // POST /api/categorias: crea una categoría
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categoria crear(@Valid @RequestBody Categoria categoria) {
        return categoriaService.crear(categoria);
    }
}
