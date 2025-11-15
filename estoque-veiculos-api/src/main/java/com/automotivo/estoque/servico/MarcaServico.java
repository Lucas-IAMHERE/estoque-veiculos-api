package com.automotivo.estoque.servico;

import com.automotivo.estoque.entidade.Marca;
import com.automotivo.estoque.repositorio.MarcaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MarcaServico {

    @Autowired
    private MarcaRepositorio marcaRepositorio;

    // CREATE / UPDATE
    public Marca salvar(Marca marca) {
        // Lógica de negócio: Validações (ex: Nome da marca não pode ser vazio)
        return marcaRepositorio.save(marca);
    }

    // READ - Buscar todos
    public List<Marca> buscarTodos() {
        return marcaRepositorio.findAll();
    }

    // READ - Buscar por ID
    public Optional<Marca> buscarPorId(Integer id) {
        return marcaRepositorio.findById(id);
    }

    // DELETE - Remover por ID
    public void remover(Integer id) {
        // Lógica de negócio: Verificar se existem Modelos/Veículos associados antes de deletar
        // O MySQL já fará isso devido ao ON DELETE CASCADE no Modelo, mas a validação aqui é boa prática.
        marcaRepositorio.deleteById(id);
    }
}