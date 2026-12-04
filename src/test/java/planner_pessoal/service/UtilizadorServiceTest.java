package planner_pessoal.service;

import planner_pessoal.model.Utilizador;
import planner_pessoal.repository.UtilizadorRepository;
import planner_pessoal.repository.TarefaRepository;
import planner_pessoal.exception.ResourceNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UtilizadorServiceTest {

    @Mock
    private UtilizadorRepository utilizadorRepository;

    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private UtilizadorService utilizadorService;

    // Testar a criação de um utilizador
    @Test
    void deveAdicionarUtilizador() {

        Utilizador utilizador = new Utilizador("Utilizador Teste", "teste@example.com");
        when(utilizadorRepository.existsByEmail(utilizador.getEmail())).thenReturn(false);
        when(utilizadorRepository.save(utilizador)).thenReturn(utilizador);
        Utilizador resultado = utilizadorService.adicionarUtilizador(utilizador);
        assertEquals("Utilizador Teste", resultado.getNome());

        verify(utilizadorRepository).save(utilizador);
    }

    // Testar a regra de email duplicado
    @Test
    void deveImpedirEmailDuplicado() {

        Utilizador utilizador = new Utilizador("Utilizador Teste", "teste@example.com");
        when(utilizadorRepository.existsByEmail(utilizador.getEmail())).thenReturn(true);
        ResponseStatusException excecao = assertThrows(ResponseStatusException.class, () -> utilizadorService.adicionarUtilizador(utilizador));
        assertEquals(HttpStatus.BAD_REQUEST, excecao.getStatusCode());
        verify(utilizadorRepository, never()).save(any(Utilizador.class));
    }

    // Testar utilizador inexistente
    @Test
    void deveLancarExcecaoQuandoUtilizadorNaoExiste() {

        when(utilizadorRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> utilizadorService.consultarPorId(999L));
    }
}