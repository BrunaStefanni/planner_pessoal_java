
package planner_pessoal.repository;

import planner_pessoal.model.Tarefa;
import planner_pessoal.model.CategoriaTarefa;
import planner_pessoal.model.EstadoTarefa;

import org.springframework.data.jpa.repository.JpaRepository;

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

}
