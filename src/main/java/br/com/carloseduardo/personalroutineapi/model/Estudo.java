package br.com.carloseduardo.personalroutineapi.model;


import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Estudo extends Tarefa{

    private String assunto;
}
