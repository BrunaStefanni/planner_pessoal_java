package planner_pessoal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "subtarefas")
public class Subtarefa implements Concluivel {

    // Identificador único da subtarefa
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome da subtarefa
    @NotBlank(message = "O nome da subtarefa é obrigatório.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nome;

    // Estado da subtarefa
    @NotNull(message = "O estado da subtarefa é obrigatório.")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoTarefa estado = EstadoTarefa.PENDENTE;

    // Tarefa principal à qual pertence a subtarefa
    @ManyToOne
    @JoinColumn(name = "tarefa_id")
    private Tarefa tarefa;

    // Construtor vazio necessário para o JPA
    public Subtarefa() {
    }

    // Construtor
    public Subtarefa(String nome) {
        this.nome = nome;
        this.estado = EstadoTarefa.PENDENTE;
    }

    // Metodo para concluir uma subtarefa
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

    public EstadoTarefa getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarefa estado) {
        this.estado = estado;
    }

    public Tarefa getTarefa() {
        return tarefa;
    }

    public void setTarefa(Tarefa tarefa) {
        this.tarefa = tarefa;
    }
}