package br.com.adelinomadureira.tarefas_restful_api.controller;

import br.com.adelinomadureira.tarefas_restful_api.model.Tarefa;
import br.com.adelinomadureira.tarefas_restful_api.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    // Endpoint para criar uma nova tarefa
    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        Tarefa tarefaSalva = tarefaRepository.save(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefaSalva);
    }

    // Endpoint para listar todas as tarefas
    @GetMapping
    public List<Tarefa> listarTarefas() {
        return tarefaRepository.findAll();
    }

    // Endpoint para buscar uma tarefa específica pelo seu ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);
        
        if (tarefaOptional.isPresent()) {
            return ResponseEntity.ok(tarefaOptional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Endpoint para atualizar uma tarefa existente
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa dadosDaTarefa) {
        Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);

        if (tarefaOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Tarefa tarefaExistente = tarefaOptional.get();
        tarefaExistente.setNome(dadosDaTarefa.getNome());
        tarefaExistente.setDataEntrega(dadosDaTarefa.getDataEntrega());
        tarefaExistente.setResponsavel(dadosDaTarefa.getResponsavel());

        final Tarefa tarefaAtualizada = tarefaRepository.save(tarefaExistente);
        return ResponseEntity.ok(tarefaAtualizada);
    }

    // Endpoint para remover uma tarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerTarefa(@PathVariable Long id) {
        // Verifica se a tarefa existe antes de tentar remover
        Optional<Tarefa> tarefa = tarefaRepository.findById(id);

        if (tarefa.isPresent()) {
            tarefaRepository.delete(tarefa.get());
            return ResponseEntity.noContent().build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}