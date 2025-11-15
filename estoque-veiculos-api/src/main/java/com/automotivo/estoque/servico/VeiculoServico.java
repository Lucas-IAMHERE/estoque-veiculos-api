package com.automotivo.estoque.servico;

import com.automotivo.estoque.entidade.Veiculo;
import com.automotivo.estoque.repositorio.VeiculoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Marca a classe como componente de serviço (lógica de negócio)
public class VeiculoService {

    // 1. Injeta o Repositório para acessar o BD
    @Autowired
    private VeiculoRepositorio veiculoRepositorio;

    // 2. Método CREATE/UPDATE (Salvar)
    public Veiculo salvar(Veiculo veiculo) {
        // **Aqui é onde você adicionaria regras de validação,
        // como verificar se o preço é positivo ou se o modelo existe.**
        return veiculoRepositorio.save(veiculo);
    }

    // 3. Método READ (Buscar Todos)
    public List<Veiculo> buscarTodos() {
        return veiculoRepositorio.findAll();
    }

    // 4. Método READ (Buscar por ID)
    public Optional<Veiculo> buscarPorId(Integer id) {
        return veiculoRepositorio.findById(id);
    }

    // 5. Método DELETE (Remover)
    public void remover(Integer id) {
        veiculoRepositorio.deleteById(id);
    }

    // **Filtros e Consultas personalizadas seriam adicionados aqui**
    // Ex: public List<Veiculo> buscarPorStatus(StatusVeiculo status) { ... }
}