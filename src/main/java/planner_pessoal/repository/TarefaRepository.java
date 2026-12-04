package planner_pessoal.repository;

import planner_pessoal.model.Tarefa;
import planner_pessoal.model.CategoriaTarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.model.Prioridade;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    // Procurar tarefas por categoria
    List<Tarefa> findByCategoria(CategoriaTarefa categoria);

    // Procurar tarefas por estado
    List<Tarefa> findByEstado(EstadoTarefa estado);

    // Procurar tarefas pelo nome
    List<Tarefa> findByNomeContainingIgnoreCase(String nome);

    // Consultar tarefas de um determinado utilizador
    List<Tarefa> findByUtilizadorId(Long utilizadorId);

    // Consultar tarefas atrasadas
    @Query("""
            SELECT t FROM Tarefa t
            WHERE t.prazo < :dataAtual
            AND t.estado <> :estado
            ORDER BY t.prazo ASC
            """)
    List<Tarefa> encontrarTarefasAtrasadas(@Param("dataAtual") LocalDate dataAtual, @Param("estado") EstadoTarefa estado);

    // Consultar tarefas dentro de um período
    @Query("""
            SELECT t FROM Tarefa t
            WHERE t.prazo BETWEEN :inicio AND :fim
            ORDER BY t.prazo ASC
            """)
    List<Tarefa> encontrarTarefasPorPeriodo(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);

    // Consultar tarefas prioritárias não concluídas
    @Query("""
            SELECT t FROM Tarefa t
            WHERE t.prioridade = :prioridade
            AND t.estado <> :estado
            ORDER BY t.prazo ASC
            """)
    List<Tarefa> encontrarTarefasPrioritarias(@Param("prioridade") Prioridade prioridade, @Param("estado") EstadoTarefa estado);
}