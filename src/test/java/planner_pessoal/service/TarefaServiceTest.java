package planner_pessoal.service;

import planner_pessoal.model.Tarefa;
import planner_pessoal.model.Subtarefa;
import planner_pessoal.model.CategoriaTarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.model.Prioridade;

import planner_pessoal.dto.EstatisticasDTO;

import planner_pessoal.repository.TarefaRepository;
import planner_pessoal.repository.UtilizadorRepository;
import planner_pessoal.repository.SubtarefaRepository;

import planner_pessoal.exception.ResourceNotFoundException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @Mock
    private UtilizadorRepository utilizadorRepository;

    @Mock
    private SubtarefaRepository subtarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    private Tarefa tarefa;

    // Preparar os dados antes de cada teste
    @BeforeEach
    void configurar() {

        tarefa = new Tarefa(
                "Estudar Java",
                CategoriaTarefa.FACULDADE,
                LocalDate.now().plusDays(5),
                Prioridade.ALTA
        );

        tarefa.setId(1L);
    }

    // Testar a criação de uma tarefa
    @Test
    void deveAdicionarTarefa() {

        when(tarefaRepository.save(tarefa)).thenAnswer(invocacao -> {

            Tarefa novaTarefa = invocacao.getArgument(0);
            novaTarefa.setId(1L);

            return novaTarefa;
        });

        Tarefa resultado = tarefaService.adicionarTarefa(tarefa);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Estudar Java", resultado.getNome());
        verify(tarefaRepository).save(tarefa);
    }

    // Testar a consulta de uma tarefa existente
    @Test
    void deveConsultarTarefaPorId() {

        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        Tarefa resultado = tarefaService.consultarPorId(1L);
        assertEquals(1L, resultado.getId());
        assertEquals("Estudar Java", resultado.getNome());
        verify(tarefaRepository).findById(1L);
    }

    // Testar a consulta de uma tarefa inexistente
    @Test
    void deveLancarExcecaoQuandoTarefaNaoExiste() {

        when(tarefaRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> tarefaService.consultarPorId(999L));
    }

    // Testar a conclusão de uma tarefa
    @Test
    void deveConcluirTarefa() {

        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        when(tarefaRepository.save(tarefa)).thenReturn(tarefa);
        Tarefa resultado = tarefaService.concluirTarefa(1L);
        assertEquals(EstadoTarefa.CONCLUIDA, resultado.getEstado());
        verify(tarefaRepository).save(tarefa);
    }

    // Testar a eliminação de uma tarefa
    @Test
    void deveEliminarTarefa() {

        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        when(subtarefaRepository.findByTarefaId(1L)).thenReturn(List.of());
        tarefaService.eliminarTarefa(1L);
        verify(tarefaRepository).delete(tarefa);
    }

    // Testar a conclusão da tarefa e das subtarefas
    @Test
    void deveConcluirTarefaCompleta() {

        Subtarefa subtarefa = new Subtarefa("Rever matéria");
        subtarefa.setId(1L);
        subtarefa.setTarefa(tarefa);

        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        when(subtarefaRepository.findByTarefaId(1L)).thenReturn(List.of(subtarefa));
        when(tarefaRepository.save(tarefa)).thenReturn(tarefa);

        Tarefa resultado = tarefaService.concluirTarefaCompleta(1L);

        assertEquals(EstadoTarefa.CONCLUIDA, resultado.getEstado());
        assertEquals(EstadoTarefa.CONCLUIDA, subtarefa.getEstado());
        verify(subtarefaRepository).saveAll(List.of(subtarefa));
        verify(tarefaRepository).save(tarefa);
    }

    // Testar o cálculo das estatísticas
    @Test
    void deveGerarEstatisticas() {

        Tarefa tarefaConcluida = new Tarefa(
                "Rever matéria",
                CategoriaTarefa.FACULDADE,
                LocalDate.now().plusDays(2),
                Prioridade.MEDIA
        );

        tarefaConcluida.concluir();
        when(tarefaRepository.findAll()).thenReturn(List.of(tarefa, tarefaConcluida));
        EstatisticasDTO resultado = tarefaService.gerarEstatisticas();

        assertEquals(2L, resultado.totalTarefas());
        assertEquals(1L, resultado.tarefasPendentes());
        assertEquals(1L, resultado.tarefasConcluidas());
        assertEquals(50.0, resultado.percentagemConclusao());
    }

    // Testar estatísticas sem tarefas
    @Test
    void deveGerarEstatisticasSemTarefas() {

        when(tarefaRepository.findAll()).thenReturn(List.of());
        EstatisticasDTO resultado = tarefaService.gerarEstatisticas();

        assertEquals(0L, resultado.totalTarefas());
        assertEquals(0.0, resultado.percentagemConclusao());
        assertTrue(resultado.tarefasPorCategoria().isEmpty());
    }
}