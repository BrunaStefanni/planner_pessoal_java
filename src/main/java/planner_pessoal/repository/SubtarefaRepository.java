package planner_pessoal.repository;

import planner_pessoal.model.Subtarefa;
import planner_pessoal.model.EstadoTarefa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubtarefaRepository
        extends JpaRepository<Subtarefa, Long> {

    List<Subtarefa> findByEstado(EstadoTarefa estado);

    List<Subtarefa> findByTarefaId(Long tarefaId);

}