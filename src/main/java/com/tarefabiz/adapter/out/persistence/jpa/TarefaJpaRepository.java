package com.tarefabiz.adapter.out.persistence.jpa;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface TarefaJpaRepository extends CrudRepository<TarefaEntity, Long> {

	@Query("SELECT t FROM TarefaEntity t WHERE t.start = :start AND t.end = :end")
	List<TarefaEntity> findTasksBetween(LocalDateTime start, LocalDateTime end);

}
