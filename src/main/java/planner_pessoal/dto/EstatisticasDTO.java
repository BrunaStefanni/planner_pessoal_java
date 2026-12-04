package planner_pessoal.dto;

import planner_pessoal.model.CategoriaTarefa;

import java.util.Map;

public record EstatisticasDTO(

        long totalTarefas,
        long tarefasPendentes,
        long tarefasEmCurso,
        long tarefasConcluidas,
        long tarefasAtrasadas,
        long tarefasPrioritarias,
        double percentagemConclusao,
        Map<CategoriaTarefa, Long> tarefasPorCategoria

) {
}