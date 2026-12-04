package planner_pessoal.service;

import planner_pessoal.model.Utilizador;
import planner_pessoal.repository.UtilizadorRepository;
import planner_pessoal.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class UtilizadorService {

    private final UtilizadorRepository utilizadorRepository;

    // Injeção de dependências pelo construtor
    public UtilizadorService(UtilizadorRepository utilizadorRepository) {
        this.utilizadorRepository = utilizadorRepository;
    }

    // Adicionar utilizador
    public Utilizador adicionarUtilizador(Utilizador utilizador) {

        if (utilizadorRepository.existsByEmail(utilizador.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Este email já está registado."
            );
        }

        utilizador.setId(null);
        return utilizadorRepository.save(utilizador);
    }

    // Consultar todos os utilizadores
    public List<Utilizador> consultarUtilizadores() {
        return utilizadorRepository.findAll();
    }

    // Consultar utilizador por ID
    public Utilizador consultarPorId(Long id) {
        return utilizadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Utilizador não encontrado com ID: " + id));
    }

    // Atualizar utilizador
    public Utilizador atualizarUtilizador(Long id, Utilizador novosDados) {

        Utilizador utilizador = consultarPorId(id);

        if (!utilizador.getEmail().equals(novosDados.getEmail())
                && utilizadorRepository.existsByEmail(novosDados.getEmail())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Este email já está registado."
            );
        }

        utilizador.setNome(novosDados.getNome());
        utilizador.setEmail(novosDados.getEmail());

        return utilizadorRepository.save(utilizador);
    }

    // Eliminar utilizador
    public void eliminarUtilizador(Long id) {
        Utilizador utilizador = consultarPorId(id);
        utilizadorRepository.delete(utilizador);
    }
}