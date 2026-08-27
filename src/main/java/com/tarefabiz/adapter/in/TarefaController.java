package com.tarefabiz.adapter.in;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tarefabiz.domain.Tarefa;
import com.tarefabiz.usecase.CriarTarefa;

@RestController
@RequestMapping(path = "/api/v1/tarefas")
public class TarefaController {

	private CriarTarefa criarTarefa;

	public TarefaController(CriarTarefa criarTarefa) {
		this.criarTarefa = criarTarefa;
	}

	@PostMapping(path = "")
	public ResponseEntity<TarefaDTO> create(TarefaDTO tarefaDTO) throws Exception {

		if(tarefaDTO == null) {
			throw new Exception("TarefaDTO don't be null");
		}

		Tarefa tarefa = Tarefa.builder()
					.name(tarefaDTO.getName())
					.description(tarefaDTO.getDescription())
					.start(tarefaDTO.getStart())
					.end(tarefaDTO.getEnd())
					.points(tarefaDTO.getPoints())
					.build();

		Tarefa tarefaNew = criarTarefa.criar(tarefa);
		tarefaDTO.setId(tarefaNew.getId());

		return ResponseEntity.status(201).body(tarefaDTO);
	}

}
