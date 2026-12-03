package com.example.proyectottech_nataliocampo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.proyectottech_nataliocampo.exception.RecursoNoEncontradoException;
import com.example.proyectottech_nataliocampo.model.Categoria;
import com.example.proyectottech_nataliocampo.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    @Autowired
    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Integer codigo) {
        return categoriaRepository.findById(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la categoría con código " + codigo));
    }

    public Categoria crear(Categoria categoria) {
        categoria.setCodigo(null);
        return categoriaRepository.save(categoria);
    }

    public Categoria buscarOCrear(String nombre, String clase) {
        return categoriaRepository.findByNombreIgnoreCaseAndClase(nombre, clase)
                .orElseGet(() -> categoriaRepository.save(new Categoria(nombre, null, clase)));
    }
}
