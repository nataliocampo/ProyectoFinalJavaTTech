package com.example.proyectottech_nataliocampo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.proyectottech_nataliocampo.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    Optional<Categoria> findByNombreIgnoreCaseAndClase(String nombre, String clase);
}
