package planner_pessoal.dto;

import planner_pessoal.model.Tarefa;
import planner_pessoal.model.CategoriaTarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.model.Prioridade;

import java.time.LocalDate;

public record TarefaDTO(

        Long id,
        String nome,
        CategoriaTarefa categoria,
        LocalDate prazo,
        EstadoTarefa estado,
        Prioridade prioridade,
        Long utilizadorId

) {

    // Converter uma entidade Tarefa num DTO
    public static TarefaDTO from(Tarefa tarefa) {

        return new TarefaDTO(
                tarefa.getId(),
                tarefa.getNome(),
                tarefa.getCategoria(),
                tarefa.getPrazo(),
                tarefa.getEstado(),
                tarefa.getPrioridade(),

                tarefa.getUtilizador() != null ? tarefa.getUtilizador().getId() : null
        );
    }
}