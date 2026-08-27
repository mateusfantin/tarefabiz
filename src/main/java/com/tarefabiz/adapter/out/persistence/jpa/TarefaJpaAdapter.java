package com.tarefabiz.adapter.out.persistence.jpa;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.tarefabiz.domain.Tarefa;
import com.tarefabiz.port.TarefaRepository;

public class TarefaJpaAdapter implements TarefaRepository {

	private TarefaJpaRepository repository;

	public TarefaJpaAdapter(TarefaJpaRepository tarefaJpaRepository) {
		this.repository = tarefaJpaRepository;
	}

	@Override
	public List<Tarefa> findTasksBetween(LocalDateTime start, LocalDateTime end) throws Exception {
		List<TarefaEntity> listTarefaEntity = repository.findTasksBetween(start, end);
		List<Tarefa> listTarefa = new ArrayList<>();
		listTarefaEntity.stream().forEach(item -> {
			try {
				listTarefa.add(convertTarefaEntityInTarefa(item));
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
		return listTarefa;
	}

	@Override
	public Tarefa saveTask(Tarefa tarefa) throws Exception {
		TarefaEntity tarefaEntity = repository.save(convertTarefaInTarefaEntity(tarefa));
		return convertTarefaEntityInTarefa(tarefaEntity);
	}

	private TarefaEntity convertTarefaInTarefaEntity(Tarefa tarefa) {
		TarefaEntity tarefaEntity = TarefaEntity.builder()
				.name(tarefa.getName())
				.description(tarefa.getDescription())
				.start(tarefa.getStart())
				.end(tarefa.getEnd())
				.points(tarefa.getPoints())
				.build();
		
		return tarefaEntity;
	}

	private Tarefa convertTarefaEntityInTarefa(TarefaEntity tarefaEntity) throws Exception {
		Tarefa tarefa = Tarefa.builder()
				.name(tarefaEntity.getName())
				.description(tarefaEntity.getDescription())
				.start(tarefaEntity.getStart())
				.end(tarefaEntity.getEnd())
				.points(tarefaEntity.getPoints())
				.build();
		
		return tarefa;
	}
}
