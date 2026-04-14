package br.com.carloseduardo.personalroutineapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_usuario")
@Data
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String email;
     /* Imagine isso no dia a dia
     *  Você tem:
     *  👤 Um usuário: Carlos, E Carlos pode ter várias tarefas: estudar Java 📘, academia 💪, pagar conta
     *  mappedBy = "usuario" ligação controlada pelo campo usuario na outra classe
     *  cascade = ALL efeito dominó
     *  @JsonIgnore não mostrar no JSON
     */
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("usuario") // <-- NOVA ANOTAÇÂO
    private List<Tarefa> tarefas;
}
