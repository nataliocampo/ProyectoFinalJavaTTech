package com.example.proyectottech_nataliocampo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectottech_nataliocampo.model.Producto;

// JpaRepository ya provee: findAll(), findById(id), save(producto) (alta y modificación),
// deleteById(id), existsById(id), count(), etc. Spring genera la implementación automáticamente.
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

}
