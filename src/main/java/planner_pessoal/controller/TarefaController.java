
package planner_pessoal.controller;

import planner_pessoal.model.Tarefa;
import planner_pessoal.model.CategoriaTarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.service.TarefaService;

import jakarta.validation.Valid;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;

import java.util.List;

import planner_pessoal.dto.EstatisticasDTO;

import planner_pessoal.dto.PageResponse;
import planner_pessoal.dto.TarefaDTO;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    private final TarefaService tarefaService;

    // Injeção de dependências pelo construtor
    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    // Consultar todas as tarefas
    @GetMapping
    public ResponseEntity<List<Tarefa>> consultarTarefas() {
        return ResponseEntity.ok(tarefaService.consultarTarefas());
    }

    // Consultar tarefa por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaService.consultarPorId(id));
    }

    // Consultar tarefas com paginação e ordenação
    @GetMapping("/paginadas")
    public ResponseEntity<PageResponse<TarefaDTO>>
    consultarTarefasPaginadas(@PageableDefault(page = 0, size = 10, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable) {

        return ResponseEntity.ok(tarefaService.consultarTarefasPaginadas(pageable));
    }

    // Adicionar tarefa
    @PostMapping
    public ResponseEntity<Tarefa> adicionarTarefa(@Valid @RequestBody Tarefa tarefa) {

        Tarefa novaTarefa = tarefaService.adicionarTarefa(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaTarefa);
    }

    // Atualizar tarefa
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa(
            @PathVariable Long id,
            @Valid @RequestBody Tarefa tarefa) {

        return ResponseEntity.ok(tarefaService.atualizarTarefa(id, tarefa));
    }

    // Concluir tarefa
    @PutMapping("/{id}/concluir")
    public ResponseEntity<Tarefa> concluirTarefa(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaService.concluirTarefa(id));
    }

    // Eliminar tarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarefa(@PathVariable Long id) {

        tarefaService.eliminarTarefa(id);
        return ResponseEntity.noContent().build();
    }

    // Consultar tarefas por categoria
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Tarefa>> consultarPorCategoria(@PathVariable CategoriaTarefa categoria) {

        return ResponseEntity.ok(tarefaService.consultarPorCategoria(categoria));
    }

    // Consultar tarefas por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Tarefa>> consultarPorEstado(@PathVariable EstadoTarefa estado) {

        return ResponseEntity.ok(tarefaService.consultarPorEstado(estado));
    }

    // Procurar tarefas pelo nome
    @GetMapping("/pesquisar")
    public ResponseEntity<List<Tarefa>> pesquisarPorNome(@RequestParam String nome) {

        return ResponseEntity.ok(tarefaService.pesquisarPorNome(nome));
    }

    // Associar uma tarefa a um utilizador
    @PutMapping("/{id}/utilizador/{utilizadorId}")
    public ResponseEntity<Tarefa> associarUtilizador(@PathVariable Long id, @PathVariable Long utilizadorId) {

        return ResponseEntity.ok(tarefaService.associarUtilizador(id, utilizadorId));
    }

    // Consultar tarefas de um utilizador
    @GetMapping("/utilizador/{utilizadorId}")
    public ResponseEntity<List<Tarefa>> consultarPorUtilizador(@PathVariable Long utilizadorId) {

        return ResponseEntity.ok(tarefaService.consultarPorUtilizador(utilizadorId));
    }

    // Concluir tarefa e todas as subtarefas
    @PutMapping("/{id}/concluir-completa")
    public ResponseEntity<Tarefa> concluirTarefaCompleta(@PathVariable Long id) {

        return ResponseEntity.ok(tarefaService.concluirTarefaCompleta(id));
    }

    // Consultar tarefas atrasadas
    @GetMapping("/atrasadas")
    public ResponseEntity<List<Tarefa>> consultarTarefasAtrasadas() {

        return ResponseEntity.ok(tarefaService.consultarTarefasAtrasadas());
    }

    // Consultar tarefas dentro de um período
    @GetMapping("/periodo")
    public ResponseEntity<List<Tarefa>> consultarTarefasPorPeriodo(

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)  // AAAA-MM-DD
            LocalDate inicio,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fim) {

        return ResponseEntity.ok(tarefaService.consultarTarefasPorPeriodo(inicio, fim));
    }

    // Consultar tarefas prioritárias
    @GetMapping("/prioritarias")
    public ResponseEntity<List<Tarefa>> consultarTarefasPrioritarias() {

        return ResponseEntity.ok(tarefaService.consultarTarefasPrioritarias());
    }

    // Consultar estatísticas gerais do Planner
    @GetMapping("/estatisticas")
    public ResponseEntity<EstatisticasDTO> consultarEstatisticas() {

        return ResponseEntity.ok(tarefaService.gerarEstatisticas());
    }

}
