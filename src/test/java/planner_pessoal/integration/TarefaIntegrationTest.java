package planner_pessoal.integration;

import planner_pessoal.model.Tarefa;
import planner_pessoal.model.CategoriaTarefa;
import planner_pessoal.model.Prioridade;
import planner_pessoal.repository.TarefaRepository;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class TarefaIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TarefaRepository tarefaRepository;

    // Testar a criação de uma tarefa pela API
    @Test
    void deveCriarTarefa() throws Exception {

        String json = """
                {
                    "nome": "Teste de integração",
                    "categoria": "FACULDADE",
                    "prazo": "2027-01-20",
                    "prioridade": "ALTA"
                }
                """;

        mockMvc.perform(
                        post("/api/tarefas").contentType(MediaType.APPLICATION_JSON).content(json)
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Teste de integração"))
                .andExpect(jsonPath("$.estado").value("PENDENTE"));
    }

    // Testar a consulta de uma tarefa existente
    @Test
    void deveConsultarTarefa() throws Exception {

        Tarefa tarefa = criarTarefaTeste();

        mockMvc.perform(
                        get("/api/tarefas/{id}", tarefa.getId())
        ).andExpect(status().isOk()).andExpect(jsonPath("$.nome").value("Tarefa de integração"));
    }

    // Testar a consulta de uma tarefa inexistente
    @Test
    void deveRetornar404() throws Exception {

        mockMvc.perform(
                        get("/api/tarefas/999999")
        ).andExpect(status().isNotFound()).andExpect(jsonPath("$.erro").exists());
    }

    // Testar a validação de dados inválidos
    @Test
    void deveRetornar400QuandoNomeInvalido() throws Exception {

        String json = """
                {
                    "nome": "",
                    "categoria": "FACULDADE",
                    "prazo": "2027-01-20",
                    "prioridade": "ALTA"
                }
                """;

        mockMvc.perform(
                        post("/api/tarefas").contentType(MediaType.APPLICATION_JSON).content(json)
        ).andExpect(status().isBadRequest()).andExpect(jsonPath("$.nome").exists());
    }

    // Testar a conclusão de uma tarefa
    @Test
    void deveConcluirTarefa() throws Exception {

        Tarefa tarefa = criarTarefaTeste();

        mockMvc.perform(
                        put("/api/tarefas/{id}/concluir", tarefa.getId())
        ).andExpect(status().isOk()).andExpect(jsonPath("$.estado").value("CONCLUIDA"));
    }

    // Testar a eliminação de uma tarefa
    @Test
    void deveEliminarTarefa() throws Exception {

        Tarefa tarefa = criarTarefaTeste();

        mockMvc.perform(
                        delete("/api/tarefas/{id}", tarefa.getId())
        ).andExpect(status().isNoContent());

        mockMvc.perform(
                        get("/api/tarefas/{id}", tarefa.getId())
        ).andExpect(status().isNotFound());
    }

    // Testar a paginação personalizada
    @Test
    void deveConsultarTarefasPaginadas() throws Exception {

        criarTarefaTeste();

        mockMvc.perform(get("/api/tarefas/paginadas")
                        .param("page", "0")
                        .param("size", "2")
                        .param("sort", "nome,asc")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.conteudo").isArray())
                .andExpect(jsonPath("$.paginaAtual").value(0))
                .andExpect(jsonPath("$.tamanhoPagina").value(2));
    }

    // Metodo auxiliar para criar dados de teste
    private Tarefa criarTarefaTeste() {

        Tarefa tarefa = new Tarefa(
                "Tarefa de integração",
                CategoriaTarefa.FACULDADE,
                LocalDate.now().plusDays(10),
                Prioridade.ALTA
        );

        return tarefaRepository.save(tarefa);
    }
}