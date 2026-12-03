
package planner_pessoal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "tarefas")
public class Tarefa {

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
    @NotBlank(message = "A categoria é obrigatória.")
    private String categoria;

    // Prazo da tarefa
    @NotNull(message = "O prazo é obrigatório.")
    private LocalDate prazo;

    // Estado da tarefa
    private boolean concluida = false;

    // Construtor vazio necessário para o JPA
    public Tarefa() {
    }

    // Construtor
    public Tarefa(String nome, String categoria, LocalDate prazo) {
        this.nome = nome;
        this.categoria = categoria;
        this.prazo = prazo;
        this.concluida = false;
    }

    // Metodo para concluir uma tarefa
    public void concluir() {
        this.concluida = true;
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getPrazo() {
        return prazo;
    }

    public void setPrazo(LocalDate prazo) {
        this.prazo = prazo;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}
