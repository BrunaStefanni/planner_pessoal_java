package planner_pessoal.service;

import planner_pessoal.model.Subtarefa;
import planner_pessoal.model.EstadoTarefa;
import planner_pessoal.repository.SubtarefaRepository;
import planner_pessoal.repository.TarefaRepository;
import planner_pessoal.exception.ResourceNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SubtarefaServiceTest {

    @Mock
    private SubtarefaRepository subtarefaRepository;

    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private SubtarefaService subtarefaService;

    // Testar a criação de uma subtarefa
    @Test
    void deveAdicionarSubtarefa() {

        Subtarefa subtarefa = new Subtarefa("Escrever documentação");
        when(subtarefaRepository.save(subtarefa)).thenReturn(subtarefa);
        Subtarefa resultado = subtarefaService.adicionarSubtarefa(subtarefa);

        assertEquals("Escrever documentação", resultado.getNome());
        assertEquals(EstadoTarefa.PENDENTE, resultado.getEstado());
        verify(subtarefaRepository).save(subtarefa);
    }

    // Testar a conclusão de uma subtarefa
    @Test
    void deveConcluirSubtarefa() {

        Subtarefa subtarefa = new Subtarefa("Escrever documentação");
        subtarefa.setId(1L);
        when(subtarefaRepository.findById(1L)).thenReturn(Optional.of(subtarefa));
        when(subtarefaRepository.save(subtarefa)).thenReturn(subtarefa);
        Subtarefa resultado = subtarefaService.concluirSubtarefa(1L);

        assertEquals(EstadoTarefa.CONCLUIDA, resultado.getEstado());
        verify(subtarefaRepository).save(subtarefa);
    }

    // Testar subtarefa inexistente
    @Test
    void deveLancarExcecaoQuandoSubtarefaNaoExiste() {

        when(subtarefaRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> subtarefaService.consultarPorId(999L));
    }
}