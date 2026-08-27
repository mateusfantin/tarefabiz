package tarefabiz.adapter.in;

import tarefabiz.adapter.out.TarefaInMemoryAdapter;
import tarefabiz.domain.Tarefa;
import tarefabiz.usecase.CriarTarefa;

public class TarefaController {
	
	private CriarTarefa criarTarefa;

	public TarefaController(CriarTarefa criarTarefa) {
		this.criarTarefa = criarTarefa;
	}

	public Tarefa create(TarefaDTO tarefaDTO) throws Exception {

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

		return tarefaNew;
	}
}
