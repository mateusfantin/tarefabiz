package com.tarefabiz.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.tarefabiz.adapter.out.persistence.jpa.TarefaJpaAdapter;
import com.tarefabiz.port.TarefaRepository;

@Configuration
public class TarefaConfiguration {
	
	@Bean
	public TarefaRepository tarefaRepository() {
		return new TarefaJpaAdapter(null);
	}

//	@Bean
//	public TarefaRepository tarefaRepository() {
//		return new TarefaInMemoryAdapter();
//	}

}
