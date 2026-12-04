package planner_pessoal.service;

import planner_pessoal.model.Subtarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.repository.SubtarefaRepository;
import planner_pessoal.exception.ResourceNotFoundException;

import planner_pessoal.model.Tarefa;
import planner_pessoal.repository.TarefaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class SubtarefaService {

    private static final Logger logger = LoggerFactory.getLogger(SubtarefaService.class);

    private final SubtarefaRepository subtarefaRepository;
    private final TarefaRepository tarefaRepository;

    // Injeção de dependências pelo construtor
    public SubtarefaService(SubtarefaRepository subtarefaRepository, TarefaRepository tarefaRepository) {

        this.subtarefaRepository = subtarefaRepository;
        this.tarefaRepository = tarefaRepository;
    }

    // Adicionar subtarefa
    public Subtarefa adicionarSubtarefa(Subtarefa subtarefa) {
        subtarefa.setId(null);
        Subtarefa novaSubtarefa = subtarefaRepository.save(subtarefa);
        logger.info("Subtarefa criada com ID: {}", novaSubtarefa.getId());
        return novaSubtarefa;
    }

    // Consultar todas as subtarefas
    public List<Subtarefa> consultarSubtarefas() {
        return subtarefaRepository.findAll();
    }

    // Consultar subtarefa por ID
    public Subtarefa consultarPorId(Long id) {
        return subtarefaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Subtarefa não encontrada com ID: " + id));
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
        Subtarefa subtarefaConcluida = subtarefaRepository.save(subtarefa);
        logger.info("Subtarefa concluída com ID: {}", id);
        return subtarefaConcluida;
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

    // Associar uma subtarefa a uma tarefa
    public Subtarefa associarTarefa(Long subtarefaId, Long tarefaId) {

        Subtarefa subtarefa = consultarPorId(subtarefaId);
        Tarefa tarefa = tarefaRepository.findById(tarefaId).orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada com ID: " + tarefaId));
        subtarefa.setTarefa(tarefa);

        return subtarefaRepository.save(subtarefa);
    }

    // Consultar subtarefas de uma tarefa
    public List<Subtarefa> consultarPorTarefa(Long tarefaId) {

        if (!tarefaRepository.existsById(tarefaId)) {
            throw new ResourceNotFoundException("Tarefa não encontrada com ID: " + tarefaId);
        }

        return subtarefaRepository.findByTarefaId(tarefaId);
    }


}