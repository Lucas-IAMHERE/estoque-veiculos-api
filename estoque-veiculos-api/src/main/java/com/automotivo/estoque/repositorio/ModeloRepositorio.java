package com.automotivo.estoque.repositorio;

import com.automotivo.estoque.entidade.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModeloRepositorio extends JpaRepository<Modelo, Integer> {
    // Métodos CRUD básicos são herdados.
}