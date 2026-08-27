package com.tarefabiz.usecase;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tarefabiz.domain.Tarefa;
import com.tarefabiz.port.TarefaRepository;

@Service
public class CriarTarefa {

	TarefaRepository tarefaRepository;

	public CriarTarefa(TarefaRepository tarefaRepository) {
		this.tarefaRepository = tarefaRepository;
	}

	public Tarefa criar(Tarefa tarefa) throws Exception {

		int valueStartDayOfWeek = tarefa.getStart().getDayOfWeek().getValue();
		int valueEndDayOfWeek = tarefa.getEnd().getDayOfWeek().getValue();

		if(valueStartDayOfWeek > 5 || valueEndDayOfWeek > 5) {
			throw new Exception("Task must be between Monday and Friday");
		}

		WeekFields weekFields = WeekFields.ISO;

		int startWeek = tarefa.getStart().get(weekFields.weekOfWeekBasedYear());
		int endWeek = tarefa.getEnd().get(weekFields.weekOfWeekBasedYear());

		int startYear = tarefa.getStart().get(weekFields.weekBasedYear());
		int endYear = tarefa.getEnd().get(weekFields.weekBasedYear());

		if (startWeek != endWeek || startYear != endYear) {
		    throw new Exception("The dates start/end must be in the same week");
		}

		List<LocalDateTime> diasTarefa = new ArrayList<>();
		Long interval = ChronoUnit.DAYS.between(tarefa.getStart(), tarefa.getEnd());
		for(int x = 0 ; x <= interval ; x++) {
			diasTarefa.add(tarefa.getStart().plusDays(x));
		}

		List<Tarefa> tarefas = tarefaRepository.findTasksBetween(tarefa.getStart(), tarefa.getEnd());

		for(LocalDateTime dia : diasTarefa) {

			List<Tarefa> listTarefasDoDia = tarefas.stream()
					.filter(tar -> tar.getStart().truncatedTo(ChronoUnit.DAYS).equals(dia.truncatedTo(ChronoUnit.DAYS)) 
							|| tar.getEnd().truncatedTo(ChronoUnit.DAYS).equals(dia.truncatedTo(ChronoUnit.DAYS)))
					.toList();

			int totalPontos = tarefa.getPoints();

			for(Tarefa tarefaDoDia : listTarefasDoDia) {
				totalPontos += tarefaDoDia.getPoints();
			}

			if(totalPontos > 100) {
				throw new Exception("Total de pontos do dia: " + dia.toString() + ". Não deve ser maior que 100 pontos");
			}
		}

		Tarefa tarefaNew = tarefaRepository.saveTask(tarefa);

		return tarefaNew;
	}
}
