package com.example.proyectottech_nataliocampo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.proyectottech_nataliocampo.exception.RecursoNoEncontradoException;
import com.example.proyectottech_nataliocampo.model.Categoria;
import com.example.proyectottech_nataliocampo.model.Producto;
import com.example.proyectottech_nataliocampo.model.ProductoIndumentaria;
import com.example.proyectottech_nataliocampo.model.ProductoTemporada;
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

    // Se modifica el producto existente; no se permite cambiar su clase (Indumentaria o Temporada)
    public Producto actualizar(Integer codigo, Producto datos) {
        Producto existente = buscarPorId(codigo);
        if (!existente.getClass().equals(datos.getClass())) {
            throw new IllegalArgumentException("No se puede cambiar la clase de un producto existente");
        }
        existente.setModelo(datos.getModelo());
        existente.setPrecio(datos.getPrecio());
        existente.setCategoria(obtenerCategoria(datos));

        if (existente instanceof ProductoIndumentaria indumentaria) {
            ProductoIndumentaria nuevos = (ProductoIndumentaria) datos;
            indumentaria.setTalle(nuevos.getTalle());
            indumentaria.setMaterial(nuevos.getMaterial());
        } else if (existente instanceof ProductoTemporada temporada) {
            temporada.setTipoTemporada(((ProductoTemporada) datos).getTipoTemporada());
        }
        return productoRepository.save(existente);
    }

    public void eliminar(Integer codigo) {
        buscarPorId(codigo);
        productoRepository.deleteById(codigo);
    }

    // La categoría se indica por nombre: si ya existe para ese tipo de producto se reutiliza, si no se crea
    private Categoria obtenerCategoria(Producto producto) {
        Categoria datos = producto.getCategoria();
        if (datos == null || datos.getNombre() == null || datos.getNombre().isBlank()) {
            throw new IllegalArgumentException("Debe indicar la categoría del producto");
        }
        String clase = producto instanceof ProductoIndumentaria ? "indumentaria" : "temporada";
        return categoriaService.buscarOCrear(datos.getNombre().trim(), clase);
    }
}
