package planner_pessoal.service;

import planner_pessoal.model.Subtarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.repository.SubtarefaRepository;
import planner_pessoal.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubtarefaService {

    private final SubtarefaRepository subtarefaRepository;

    // Injeção de dependências pelo construtor
    public SubtarefaService(SubtarefaRepository subtarefaRepository) {
        this.subtarefaRepository = subtarefaRepository;
    }

    // Adicionar subtarefa
    public Subtarefa adicionarSubtarefa(Subtarefa subtarefa) {
        subtarefa.setId(null);
        return subtarefaRepository.save(subtarefa);
    }

    // Consultar todas as subtarefas
    public List<Subtarefa> consultarSubtarefas() {
        return subtarefaRepository.findAll();
    }

    // Consultar subtarefa por ID
    public Subtarefa consultarPorId(Long id) {
        return subtarefaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subtarefa não encontrada com ID: " + id));
    }

    // Atualizar subtarefa
    public Subtarefa atualizarSubtarefa(Long id, Subtarefa novosDados) {

        Subtarefa subtarefa = consultarPorId(id);

        subtarefa.setNome(novosDados.getNome());
        subtarefa.setEstado(novosDados.getEstado());

        return subtarefaRepository.save(subtarefa);
    }

    // Concluir subtarefa
    public Subtarefa concluirSubtarefa(Long id) {

        Subtarefa subtarefa = consultarPorId(id);
        subtarefa.concluir();

        return subtarefaRepository.save(subtarefa);
    }

    // Eliminar subtarefa
    public void eliminarSubtarefa(Long id) {

        Subtarefa subtarefa = consultarPorId(id);
        subtarefaRepository.delete(subtarefa);
    }

    // Consultar subtarefas por estado
    public List<Subtarefa> consultarPorEstado(EstadoTarefa estado) {
        return subtarefaRepository.findByEstado(estado);
    }
}