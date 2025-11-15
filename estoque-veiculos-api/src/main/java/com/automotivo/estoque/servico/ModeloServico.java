package com.automotivo.estoque.servico;

import com.automotivo.estoque.entidade.Modelo;
import com.automotivo.estoque.repositorio.ModeloRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModeloServico {

    @Autowired
    private ModeloRepositorio modeloRepositorio;

    // CREATE / UPDATE
    public Modelo salvar(Modelo modelo) {
        // Lógica de negócio: Validação para garantir que a Marca associada exista.
        return modeloRepositorio.save(modelo);
    }

    // READ - Buscar todos
    public List<Modelo> buscarTodos() {
        return modeloRepositorio.findAll();
    }

    // READ - Buscar por ID
    public Optional<Modelo> buscarPorId(Integer id) {
        return modeloRepositorio.findById(id);
    }

    // DELETE - Remover por ID
    public void remover(Integer id) {
        // Lógica de negócio: O banco impedirá a exclusão se houver Veículos associados (ON DELETE RESTRICT).
        modeloRepositorio.deleteById(id);
    }
}