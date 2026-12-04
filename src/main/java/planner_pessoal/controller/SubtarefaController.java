package planner_pessoal.controller;

import planner_pessoal.model.Subtarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.service.SubtarefaService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subtarefas")
public class SubtarefaController {

    private final SubtarefaService subtarefaService;

    // Injeção de dependências pelo construtor
    public SubtarefaController(SubtarefaService subtarefaService) {
        this.subtarefaService = subtarefaService;
    }

    // Consultar todas as subtarefas
    @GetMapping
    public ResponseEntity<List<Subtarefa>> consultarSubtarefas() {

        return ResponseEntity.ok(subtarefaService.consultarSubtarefas());
    }

    // Consultar subtarefa por ID
    @GetMapping("/{id}")
    public ResponseEntity<Subtarefa> consultarPorId(@PathVariable Long id) {

        return ResponseEntity.ok(subtarefaService.consultarPorId(id));
    }

    // Adicionar subtarefa
    @PostMapping
    public ResponseEntity<Subtarefa> adicionarSubtarefa(@Valid @RequestBody Subtarefa subtarefa) {

        Subtarefa novaSubtarefa = subtarefaService.adicionarSubtarefa(subtarefa);

        return ResponseEntity.status(HttpStatus.CREATED).body(novaSubtarefa);
    }

    // Atualizar subtarefa
    @PutMapping("/{id}")
    public ResponseEntity<Subtarefa> atualizarSubtarefa(@PathVariable Long id, @Valid @RequestBody Subtarefa subtarefa) {

        return ResponseEntity.ok(subtarefaService.atualizarSubtarefa(id, subtarefa));
    }

    // Concluir subtarefa
    @PutMapping("/{id}/concluir")
    public ResponseEntity<Subtarefa> concluirSubtarefa(@PathVariable Long id) {

        return ResponseEntity.ok(subtarefaService.concluirSubtarefa(id));
    }

    // Eliminar subtarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSubtarefa(@PathVariable Long id) {

        subtarefaService.eliminarSubtarefa(id);

        return ResponseEntity.noContent().build();
    }

    // Consultar subtarefas por estado
    @GetMapping("/estado")
    public ResponseEntity<List<Subtarefa>> consultarPorEstado(@RequestParam EstadoTarefa estado) {

        return ResponseEntity.ok(subtarefaService.consultarPorEstado(estado));
    }

    // Associar uma subtarefa a uma tarefa
    @PutMapping("/{id}/tarefa/{tarefaId}")
    public ResponseEntity<Subtarefa> associarTarefa(@PathVariable Long id, @PathVariable Long tarefaId) {

        return ResponseEntity.ok(subtarefaService.associarTarefa(id, tarefaId));
    }

    // Consultar subtarefas de uma tarefa
    @GetMapping("/tarefa/{tarefaId}")
    public ResponseEntity<List<Subtarefa>> consultarPorTarefa(@PathVariable Long tarefaId) {

        return ResponseEntity.ok(subtarefaService.consultarPorTarefa(tarefaId));
    }

}