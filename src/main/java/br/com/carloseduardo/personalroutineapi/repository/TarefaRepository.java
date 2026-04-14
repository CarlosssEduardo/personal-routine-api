package br.com.carloseduardo.personalroutineapi.repository;

import br.com.carloseduardo.personalroutineapi.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
