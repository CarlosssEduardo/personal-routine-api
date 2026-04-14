package br.com.carloseduardo.personalroutineapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table (name = "tb_Tarefa")
@Inheritance(strategy = InheritanceType.JOINED) // 🟢 "Cada classe herdeira terá tabela própria ligada pela chave do pai."
@Data // Lombok gerando getters, setter e toString
@NoArgsConstructor // Constructor vazio obrigatória do JPA
// 1. Avisa que vamos usar uma propriedade no JSON chamada "tipo" para decidir a classe
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "tipo")
// 2. Mapeia a palavra que vem no JSON para a classe correta
@JsonSubTypes({
        @JsonSubTypes.Type(value = Treino.class, name = "treino"),
        @JsonSubTypes.Type(value = Estudo.class, name = "estudo"),
        @JsonSubTypes.Type(value = Lazer.class, name = "lazer"),
        @JsonSubTypes.Type(value = Alimentacao.class, name = "alimentacao")
})
public abstract class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime horario;

    private boolean concluida;

    @ManyToOne
    @JoinColumn(name = "usuário_id") // Cria uma coluna de chave estrangeira (FK) na tabela de tarefas
    @JsonIgnoreProperties("tarefas") // <-- NOVA ANOTAÇÂO
    private Usuario usuario;

}
