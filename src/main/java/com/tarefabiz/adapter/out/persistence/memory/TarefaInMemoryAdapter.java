package com.tarefabiz.adapter.out.persistence.memory;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.tarefabiz.domain.Tarefa;
import com.tarefabiz.port.TarefaRepository;

public class TarefaInMemoryAdapter implements TarefaRepository {
	
	public Tarefa mockTarefa(Integer points) throws Exception {

		Tarefa tar = Tarefa.builder()
				.name("Teste")
				.description("Teste ABC")
				.start(LocalDateTime.now())
				.end(LocalDateTime.now().plusDays(1))
				.points(points != null ? points : 0)
				.build();

		return tar;
	}
	
	public List<Tarefa> mockTarefas() throws Exception {
		List<Tarefa> tarefas = new ArrayList<>();
		Tarefa tar1 = Tarefa.builder()
				.name("Teste")
				.description("Teste ABC")
				.start(LocalDateTime.now())
				.end(LocalDateTime.now().plusDays(1))
				.points(50)
				.build();
				
		Tarefa tar2 = Tarefa.builder()
				.name("Teste")
				.description("Teste ABC")
				.start(LocalDateTime.now())
				.end(LocalDateTime.now().plusDays(2))
				.points(25)
				.build();
		
		Tarefa tar3 = Tarefa.builder()
				.name("Teste")
				.description("Teste ABC")
				.start(LocalDateTime.now())
				.end(LocalDateTime.now().plusDays(3))
				.points(15)
				.build();

		tarefas.add(tar1);
		tarefas.add(tar2);
		tarefas.add(tar3);

		return tarefas;
	}

	@Override
	public List<Tarefa> findTasksBetween(LocalDateTime start, LocalDateTime end) throws Exception {
		return mockTarefas();
	}

	@Override
	public Tarefa saveTask(Tarefa tarefa) throws Exception {
		Tarefa tar1 = Tarefa.builder()
				.name(tarefa.getName())
				.description(tarefa.getDescription())
				.start(tarefa.getStart())
				.end(tarefa.getEnd())
				.points(tarefa.getPoints())
				.build();

		return tar1;
	}

}
