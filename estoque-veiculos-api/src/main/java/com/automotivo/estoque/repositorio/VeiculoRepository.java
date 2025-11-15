package com.automotivo.estoque.repositorio;

import com.automotivo.estoque.entidade.StatusVeiculo;
import com.automotivo.estoque.entidade.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeiculoRepositorio extends JpaRepository<Veiculo, Integer> {

    // Método customizado para buscar veículos por status
    List<Veiculo> findByStatus(StatusVeiculo status);

    // O Spring JPA gera a query automaticamente a partir do nome do método.
}