package com.tarefabiz.port;

import java.time.LocalDateTime;
import java.util.List;

import com.tarefabiz.domain.Tarefa;

public interface TarefaRepository {

	List<Tarefa> findTasksBetween(LocalDateTime start, LocalDateTime end) throws Exception;

	Tarefa saveTask(Tarefa tarefa) throws Exception;
}
