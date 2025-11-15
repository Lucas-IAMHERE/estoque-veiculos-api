package com.automotivo.estoque.controle;

import com.automotivo.estoque.entidade.Veiculo;
import com.automotivo.estoque.servico.VeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // 1. Marca a classe como um controlador REST
@RequestMapping("/api/veiculos") // 2. Define o caminho base da URL
public class VeiculoControle {

    // Injeta a camada de Serviço para acessar os métodos de negócio
    @Autowired
    private VeiculoService veiculoService;

    // A. Endpoint para CADASTRAR/ATUALIZAR (CREATE/UPDATE)
    // POST http://localhost:8080/api/veiculos
    @PostMapping
    public ResponseEntity<Veiculo> salvarVeiculo(@RequestBody Veiculo veiculo) {
        Veiculo novoVeiculo = veiculoService.salvar(veiculo);
        // Retorna 200 OK com o objeto Veículo salvo/atualizado
        return ResponseEntity.ok(novoVeiculo);
    }

    // B. Endpoint para LISTAR TODOS (READ ALL)
    // GET http://localhost:8080/api/veiculos
    @GetMapping
    public List<Veiculo> listarTodos() {
        return veiculoService.buscarTodos();
    }

    // C. Endpoint para BUSCAR POR ID (READ ONE)
    // GET http://localhost:8080/api/veiculos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> buscarPorId(@PathVariable Integer id) {
        // Se encontrar, retorna 200 OK com o objeto; senão, retorna 404 NOT FOUND
        return veiculoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // D. Endpoint para REMOVER (DELETE)
    // DELETE http://localhost:8080/api/veiculos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerVeiculo(@PathVariable Integer id) {
        veiculoService.remover(id);
        // Retorna 204 NO CONTENT (sucesso sem corpo na resposta)
        return ResponseEntity.noContent().build();
    }
}