package planner_pessoal.service;

import planner_pessoal.model.Utilizador;
import planner_pessoal.repository.UtilizadorRepository;
import planner_pessoal.exception.ResourceNotFoundException;
import planner_pessoal.repository.TarefaRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class UtilizadorService {

    private static final Logger logger = LoggerFactory.getLogger(UtilizadorService.class);

    private final UtilizadorRepository utilizadorRepository;
    private final TarefaRepository tarefaRepository;

    // Injeção de dependências pelo construtor
    public UtilizadorService(UtilizadorRepository utilizadorRepository, TarefaRepository tarefaRepository) {

        this.utilizadorRepository = utilizadorRepository;
        this.tarefaRepository = tarefaRepository;
    }

    // Adicionar utilizador
    public Utilizador adicionarUtilizador(Utilizador utilizador) {

        if (utilizadorRepository.existsByEmail(utilizador.getEmail())) {
            logger.warn("Tentativa de registo com email duplicado.");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este email já está registado.");
        }

        utilizador.setId(null);
        Utilizador novoUtilizador = utilizadorRepository.save(utilizador);
        logger.info("Utilizador criado com ID: {}", novoUtilizador.getId());
        return novoUtilizador;
    }

    // Consultar todos os utilizadores
    public List<Utilizador> consultarUtilizadores() {
        return utilizadorRepository.findAll();
    }

    // Consultar utilizador por ID
    public Utilizador consultarPorId(Long id) {
        return utilizadorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Utilizador não encontrado com ID: " + id));
    }

    // Atualizar utilizador
    public Utilizador atualizarUtilizador(Long id, Utilizador novosDados) {

        Utilizador utilizador = consultarPorId(id);

        if (!utilizador.getEmail().equals(novosDados.getEmail()) && utilizadorRepository.existsByEmail(novosDados.getEmail())) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este email já está registado.");
        }

        utilizador.setNome(novosDados.getNome());
        utilizador.setEmail(novosDados.getEmail());

        return utilizadorRepository.save(utilizador);
    }

    // Eliminar utilizador
    public void eliminarUtilizador(Long id) {

        Utilizador utilizador = consultarPorId(id);

        if (!tarefaRepository.findByUtilizadorId(id).isEmpty()) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não é possível eliminar um utilizador com tarefas associadas.");
        }

        utilizadorRepository.delete(utilizador);
    }
}