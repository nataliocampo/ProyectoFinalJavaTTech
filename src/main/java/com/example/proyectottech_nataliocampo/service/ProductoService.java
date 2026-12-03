package com.example.proyectottech_nataliocampo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.proyectottech_nataliocampo.exception.RecursoNoEncontradoException;
import com.example.proyectottech_nataliocampo.model.Categoria;
import com.example.proyectottech_nataliocampo.model.Producto;
import com.example.proyectottech_nataliocampo.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaService categoriaService;

    @Autowired
    public ProductoService(ProductoRepository productoRepository, CategoriaService categoriaService) {
        this.productoRepository = productoRepository;
        this.categoriaService = categoriaService;
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Integer codigo) {
        return productoRepository.findById(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el producto con código " + codigo));
    }

    public Producto crear(Producto producto) {
        producto.setCodigo(null);
        producto.setCategoria(obtenerCategoria(producto));
        return productoRepository.save(producto);
    }

    // Se modifica el producto existente para conservar su subtipo (Indumentaria o Temporada)
    public Producto actualizar(Integer codigo, Producto datos) {
        Producto existente = buscarPorId(codigo);
        existente.setTipo(datos.getTipo());
        existente.setModelo(datos.getModelo());
        existente.setPrecio(datos.getPrecio());
        existente.setCategoria(obtenerCategoria(datos));
        return productoRepository.save(existente);
    }

    public void eliminar(Integer codigo) {
        buscarPorId(codigo);
        productoRepository.deleteById(codigo);
    }

    // Todo producto debe pertenecer a una categoría existente
    private Categoria obtenerCategoria(Producto producto) {
        if (producto.getCategoria() == null || producto.getCategoria().getCodigo() == null) {
            throw new IllegalArgumentException("Debe indicar la categoría del producto");
        }
        return categoriaService.buscarPorId(producto.getCategoria().getCodigo());
    }
}
