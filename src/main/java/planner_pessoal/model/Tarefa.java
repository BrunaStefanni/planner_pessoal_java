
package planner_pessoal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "tarefas")

public class Tarefa implements Concluivel {

    // Identificador único da tarefa
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome da tarefa
    @NotBlank(message = "O nome da tarefa é obrigatório.")
    @Size(max = 100, message = "O nome não pode ultrapassar 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String nome;

    // Categoria da tarefa
    @NotNull(message = "A categoria é obrigatória.")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CategoriaTarefa categoria;

    // Prazo da tarefa
    @NotNull(message = "O prazo é obrigatório.")
    private LocalDate prazo;

    // Estado da tarefa
    @NotNull(message = "O estado é obrigatório.")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoTarefa estado = EstadoTarefa.PENDENTE;

    // Prioridade da tarefa
    @NotNull(message = "A prioridade é obrigatória.")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Prioridade prioridade = Prioridade.MEDIA;

    // Utilizador responsável pela tarefa
    @ManyToOne
    @JoinColumn(name = "utilizador_id")
    private Utilizador utilizador;

    // Construtor vazio necessário para o JPA
    public Tarefa() {
    }

    // Construtor
    public Tarefa(String nome, CategoriaTarefa categoria, LocalDate prazo, Prioridade prioridade) {

        this.nome = nome;
        this.categoria = categoria;
        this.prazo = prazo;
        this.prioridade = prioridade;
        this.estado = EstadoTarefa.PENDENTE;
    }

    // Metodo para concluir uma tarefa
    @Override
    public void concluir() {

        this.estado = EstadoTarefa.CONCLUIDA;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

    public String getNome() {

        return nome;
    }

    public void setNome(String nome) {

        this.nome = nome;
    }

    public CategoriaTarefa getCategoria() {

        return categoria;
    }

    public void setCategoria(CategoriaTarefa categoria) {
        this.categoria = categoria;
    }

    public LocalDate getPrazo() {

        return prazo;
    }

    public void setPrazo(LocalDate prazo) {

        this.prazo = prazo;
    }

    public EstadoTarefa getEstado() {

        return estado;
    }

    public void setEstado(EstadoTarefa estado) {

        this.estado = estado;
    }

    public Prioridade getPrioridade() {

        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {

        this.prioridade = prioridade;
    }

    public Utilizador getUtilizador() {
        return utilizador;
    }

    public void setUtilizador(Utilizador utilizador) {
        this.utilizador = utilizador;
    }

}
