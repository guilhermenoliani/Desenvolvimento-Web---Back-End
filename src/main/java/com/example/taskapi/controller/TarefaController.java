package com.example.taskapi.controller;

import com.example.taskapi.model.Tarefa;
import com.example.taskapi.repository.TarefaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    private final TarefaRepository tarefaRepository;

    public TarefaController(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    // Criar várias tarefas
    @PostMapping
    public List<Tarefa> criarTarefas(@RequestBody List<Tarefa> tarefas) {
        return tarefaRepository.saveAll(tarefas);
    }

    // Listar todas as tarefas
    @GetMapping
    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable Long id) {
        return tarefaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar tarefa (pode passar seu nome no corpo da requisição)
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        return tarefaRepository.findById(id)
                .map(tarefa -> {
                    tarefa.setNome(tarefaAtualizada.getNome());
                    tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());
                    tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
                    return ResponseEntity.ok(tarefaRepository.save(tarefa));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Deletar tarefa por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletarTarefa(@PathVariable Long id) {
        if (!tarefaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        tarefaRepository.deleteById(id);

        Map<String, String> resposta = new HashMap<>();
        resposta.put("mensagem", "Tarefa com ID " + id + " foi deletada com sucesso!");

        return ResponseEntity.ok(resposta);
    }

    // Deletar todas as tarefas
    @DeleteMapping
    public ResponseEntity<Map<String, String>> deletarTodas() {
        tarefaRepository.deleteAll();

        Map<String, String> resposta = new HashMap<>();
        resposta.put("mensagem", "Todas as tarefas foram deletadas com sucesso!");

        return ResponseEntity.ok(resposta);
    }
}
