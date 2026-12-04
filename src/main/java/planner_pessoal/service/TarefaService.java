
package planner_pessoal.service;

import planner_pessoal.model.Tarefa;
import planner_pessoal.model.CategoriaTarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.repository.TarefaRepository;
import planner_pessoal.exception.ResourceNotFoundException;

import planner_pessoal.model.Utilizador;
import planner_pessoal.model.Subtarefa;
import planner_pessoal.model.Concluivel;

import planner_pessoal.model.Prioridade;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import planner_pessoal.repository.UtilizadorRepository;
import planner_pessoal.repository.SubtarefaRepository;

import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

import planner_pessoal.dto.EstatisticasDTO;

import java.util.Map;
import java.util.stream.Collectors;

import planner_pessoal.dto.PageResponse;
import planner_pessoal.dto.TarefaDTO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class TarefaService {

    private static final Logger logger = LoggerFactory.getLogger(TarefaService.class);

    private final TarefaRepository tarefaRepository;
    private final UtilizadorRepository utilizadorRepository;
    private final SubtarefaRepository subtarefaRepository;

    // Injeção de dependências pelo construtor
    public TarefaService(TarefaRepository tarefaRepository, UtilizadorRepository utilizadorRepository, SubtarefaRepository subtarefaRepository) {

        this.tarefaRepository = tarefaRepository;
        this.utilizadorRepository = utilizadorRepository;
        this.subtarefaRepository = subtarefaRepository;
    }

    // Adicionar uma nova tarefa
    public Tarefa adicionarTarefa(Tarefa tarefa) {
        tarefa.setId(null);
        Tarefa novaTarefa = tarefaRepository.save(tarefa);
        logger.info("Tarefa criada com ID: {}", novaTarefa.getId());
        return novaTarefa;
    }

    // Consultar todas as tarefas
    public List<Tarefa> consultarTarefas() {
        return tarefaRepository.findAll();
    }

    // Consultar tarefa por ID
    public Tarefa consultarPorId(Long id) {
        return tarefaRepository.findById(id).orElseThrow(() -> {
            logger.warn("Tarefa não encontrada com ID: {}", id);
            return new ResourceNotFoundException("Tarefa não encontrada com ID: " + id);
        });
    }

    // Consultar tarefas por categoria
    public List<Tarefa> consultarPorCategoria(CategoriaTarefa categoria) {
        return tarefaRepository.findByCategoria(categoria);
    }

    // Consultar tarefas por estado
    public List<Tarefa> consultarPorEstado(EstadoTarefa estado) {
        return tarefaRepository.findByEstado(estado);
    }

    // Concluir uma tarefa
    public Tarefa concluirTarefa(Long id) {
        Tarefa tarefa = consultarPorId(id);
        tarefa.concluir();
        Tarefa tarefaConcluida = tarefaRepository.save(tarefa);
        logger.info("Tarefa concluída com ID: {}", id);
        return tarefaConcluida;
    }

    // Eliminar tarefa e respetivas subtarefas
    @Transactional
    public void eliminarTarefa(Long id) {
        Tarefa tarefa = consultarPorId(id);
        List<Subtarefa> subtarefas = subtarefaRepository.findByTarefaId(id);
        subtarefaRepository.deleteAll(subtarefas);
        tarefaRepository.delete(tarefa);
        logger.info("Eliminação solicitada para tarefa ID: {} e {} subtarefas", id, subtarefas.size());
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

    // Consultar tarefas com paginação e DTO
    public PageResponse<TarefaDTO> consultarTarefasPaginadas(
            Pageable pageable) {

        Page<Tarefa> pagina = tarefaRepository.findAll(pageable);

        Page<TarefaDTO> paginaDTO = pagina.map(TarefaDTO::from);

        return PageResponse.from(paginaDTO);
    }

    // Associar uma tarefa a um utilizador
    public Tarefa associarUtilizador(Long tarefaId, Long utilizadorId) {

        Tarefa tarefa = consultarPorId(tarefaId);
        Utilizador utilizador = utilizadorRepository.findById(utilizadorId).orElseThrow(() -> new ResourceNotFoundException("Utilizador não encontrado com ID: " + utilizadorId));

        tarefa.setUtilizador(utilizador);
        return tarefaRepository.save(tarefa);
    }

    // Consultar tarefas de um utilizador
    public List<Tarefa> consultarPorUtilizador(Long utilizadorId) {

        if (!utilizadorRepository.existsById(utilizadorId)) {
            throw new ResourceNotFoundException("Utilizador não encontrado com ID: " + utilizadorId);
        }

        return tarefaRepository.findByUtilizadorId(utilizadorId);
    }

    // Concluir uma tarefa e todas as suas subtarefas
    @Transactional
    public Tarefa concluirTarefaCompleta(Long id) {

        Tarefa tarefa = consultarPorId(id);

        List<Subtarefa> subtarefas = subtarefaRepository.findByTarefaId(id);
        List<Concluivel> itens = new ArrayList<>();

        itens.add(tarefa);
        itens.addAll(subtarefas);
        itens.forEach(Concluivel::concluir);

        subtarefaRepository.saveAll(subtarefas);

        return tarefaRepository.save(tarefa);
    }

    // Consultar tarefas atrasadas
    public List<Tarefa> consultarTarefasAtrasadas() {

        return tarefaRepository.encontrarTarefasAtrasadas(LocalDate.now(), EstadoTarefa.CONCLUIDA);
    }

    // Consultar tarefas dentro de um período
    public List<Tarefa> consultarTarefasPorPeriodo(LocalDate inicio, LocalDate fim) {

        if (inicio.isAfter(fim)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A data inicial não pode ser posterior à data final.");
        }

        return tarefaRepository.encontrarTarefasPorPeriodo(inicio, fim);
    }

    // Consultar tarefas de prioridade alta não concluídas
    public List<Tarefa> consultarTarefasPrioritarias() {

        return tarefaRepository.encontrarTarefasPrioritarias(Prioridade.ALTA, EstadoTarefa.CONCLUIDA);
    }

    // Gerar estatísticas gerais do Planner
    public EstatisticasDTO gerarEstatisticas() {

        logger.debug("A gerar estatísticas gerais do Planner.");

        List<Tarefa> tarefas = tarefaRepository.findAll();

        LocalDate hoje = LocalDate.now();

        // Total de tarefas
        long total = tarefas.size();

        // Contar tarefas pendentes
        long pendentes = tarefas.stream().filter(tarefa -> tarefa.getEstado() == EstadoTarefa.PENDENTE).count();

        // Contar tarefas em curso
        long emCurso = tarefas.stream().filter(tarefa -> tarefa.getEstado() == EstadoTarefa.EM_CURSO).count();

        // Contar tarefas concluídas
        long concluidas = tarefas.stream().filter(tarefa -> tarefa.getEstado() == EstadoTarefa.CONCLUIDA).count();

        // Contar tarefas atrasadas
        long atrasadas = tarefas.stream().filter(tarefa -> tarefa.getPrazo().isBefore(hoje)).filter(tarefa -> tarefa.getEstado() != EstadoTarefa.CONCLUIDA).count();

        // Contar tarefas prioritárias não concluídas
        long prioritarias = tarefas.stream().filter(tarefa -> tarefa.getPrioridade() == Prioridade.ALTA).filter(tarefa -> tarefa.getEstado() != EstadoTarefa.CONCLUIDA).count();

        // Calcular a percentagem de conclusão
        double percentagem = total == 0 ? 0.0 : (concluidas * 100.0) / total;

        // Arredondar para duas casas decimais
        percentagem = Math.round(percentagem * 100.0) / 100.0;

        // Agrupar tarefas por categoria
        Map<CategoriaTarefa, Long> porCategoria = tarefas.stream().collect(Collectors.groupingBy(Tarefa::getCategoria, Collectors.counting()));

        // Devolver o resumo das estatísticas
        return new EstatisticasDTO(total, pendentes, emCurso, concluidas, atrasadas, prioritarias, percentagem, porCategoria);
    }
}
