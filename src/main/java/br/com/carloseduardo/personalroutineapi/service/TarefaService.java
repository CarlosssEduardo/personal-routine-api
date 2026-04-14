package br.com.carloseduardo.personalroutineapi.service;

import br.com.carloseduardo.personalroutineapi.model.Tarefa;
import br.com.carloseduardo.personalroutineapi.repository.TarefaRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    // 🟢 "Me entregue uma tarefa que eu valido e guardo."
    public Tarefa salvarTarefa(Tarefa tarefa) {
        if (tarefa.getHorario() != null && tarefa.getHorario().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("ERRO: Não é possível agendar uma tarefa no passado. A máquina do tempo ainda não foi inventada!");
        }

        return tarefaRepository.save(tarefa);
    }

    // Para listar tudo.
    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }
}
