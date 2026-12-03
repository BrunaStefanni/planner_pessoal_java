
package planner_pessoal.service;

import planner_pessoal.model.Tarefa;
import planner_pessoal.model.CategoriaTarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.repository.TarefaRepository;
import planner_pessoal.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    // Injeção de dependências pelo construtor
    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    // Adicionar tarefa
    public Tarefa adicionarTarefa(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    // Consultar todas as tarefas
    public List<Tarefa> consultarTarefas() {
        return tarefaRepository.findAll();
    }


    // Consultar tarefa por ID
    public Tarefa consultarPorId(Long id) {

        return tarefaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada com ID: " + id));
    }

    // Consultar tarefas por categoria
    public List<Tarefa> consultarPorCategoria(CategoriaTarefa categoria) {
        return tarefaRepository.findByCategoria(categoria);
    }

    // Consultar tarefas por estado
    public List<Tarefa> consultarPorEstado(EstadoTarefa estado) {
        return tarefaRepository.findByEstado(estado);
    }

    // Concluir tarefa
    public Tarefa concluirTarefa(Long id) {

        Tarefa tarefa = consultarPorId(id);
        tarefa.concluir();
        return tarefaRepository.save(tarefa);
    }

    // Eliminar tarefa
    public void eliminarTarefa(Long id) {

        Tarefa tarefa = consultarPorId(id);
        tarefaRepository.delete(tarefa);
    }

    // Atualizar tarefa
    public Tarefa atualizarTarefa(Long id, Tarefa novosDados) {

        Tarefa tarefa = consultarPorId(id);

        tarefa.setNome(novosDados.getNome());
        tarefa.setCategoria(novosDados.getCategoria());
        tarefa.setPrazo(novosDados.getPrazo());
        tarefa.setPrioridade(novosDados.getPrioridade());
        tarefa.setEstado(novosDados.getEstado());

        return tarefaRepository.save(tarefa);
    }

    // Pesquisar tarefas pelo nome
    public List<Tarefa> pesquisarPorNome(String nome) {

        return tarefaRepository.findByNomeContainingIgnoreCase(nome);

    }

    // Consultar tarefas com paginação e ordenação
    public Page<Tarefa> consultarTarefasPaginadas(Pageable pageable) {

        return tarefaRepository.findAll(pageable);
    }
}
