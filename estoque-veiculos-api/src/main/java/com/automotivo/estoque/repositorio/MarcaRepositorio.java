package com.automotivo.estoque.repositorio;

import com.automotivo.estoque.entidade.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// JpaRepository<Entidade, TipoDaChavePrimária>
@Repository
public interface MarcaRepositorio extends JpaRepository<Marca, Integer> {
    // Métodos CRUD básicos (save, findById, findAll, delete) são herdados.
}