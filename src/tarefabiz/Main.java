package tarefabiz;

import java.time.LocalDateTime;

import tarefabiz.adapter.in.TarefaController;
import tarefabiz.adapter.in.TarefaDTO;
import tarefabiz.adapter.out.TarefaInMemoryAdapter;
import tarefabiz.usecase.CriarTarefa;

public class Main {

	public static void main(String args[]) throws Exception {

		TarefaInMemoryAdapter tarefaInMemory = new TarefaInMemoryAdapter();
//		CriarTarefa criarTarefa = new CriarTarefa(tarefaInMemory);
//
//		Tarefa tarefa = tarefaInMemory.mockTarefa(10);
//		tarefa.setEnd(LocalDateTime.now().plusHours(2));
//
//		Tarefa tarefaNew = criarTarefa.criar(tarefa);
//		System.out.println(tarefaNew.toString());

		TarefaController tarefaController = new TarefaController(new CriarTarefa());
		TarefaDTO tarefaDTO = new TarefaDTO();
		tarefaDTO.setName("Teste");
		tarefaDTO.setDescription("TEste");
		tarefaDTO.setStart(LocalDateTime.now());
		tarefaDTO.setEnd(LocalDateTime.now().plusHours(2));
		tarefaDTO.setPoints(5);
		tarefaController.create(tarefaDTO);

	}
}
