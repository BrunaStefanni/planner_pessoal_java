package planner_pessoal.controller;

import planner_pessoal.model.Utilizador;
import planner_pessoal.service.UtilizadorService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilizadores")
public class UtilizadorController {

    private final UtilizadorService utilizadorService;

    // Injeção de dependências pelo construtor
    public UtilizadorController(UtilizadorService utilizadorService) {
        this.utilizadorService = utilizadorService;
    }

    // Consultar todos os utilizadores
    @GetMapping
    public ResponseEntity<List<Utilizador>> consultarUtilizadores() {
        return ResponseEntity.ok(utilizadorService.consultarUtilizadores());
    }

    // Consultar utilizador por ID
    @GetMapping("/{id}")
    public ResponseEntity<Utilizador> consultarPorId(@PathVariable Long id) {

        return ResponseEntity.ok(utilizadorService.consultarPorId(id));
    }

    // Adicionar utilizador
    @PostMapping
    public ResponseEntity<Utilizador> adicionarUtilizador(@Valid @RequestBody Utilizador utilizador) {

        Utilizador novoUtilizador = utilizadorService.adicionarUtilizador(utilizador);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoUtilizador);
    }

    // Atualizar utilizador
    @PutMapping("/{id}")
    public ResponseEntity<Utilizador> atualizarUtilizador(@PathVariable Long id, @Valid @RequestBody Utilizador utilizador) {

        return ResponseEntity.ok(utilizadorService.atualizarUtilizador(id, utilizador));
    }

    // Eliminar utilizador
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUtilizador(@PathVariable Long id) {

        utilizadorService.eliminarUtilizador(id);

        return ResponseEntity.noContent().build();
    }
}