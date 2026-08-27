package com.tarefabiz.adapter.in;

import java.time.LocalDateTime;

public class TarefaDTO {

	private Long id;

	private String name;

	private String description;

	private LocalDateTime start;

	private LocalDateTime end;

	private Integer points = 0;

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public LocalDateTime getStart() {
		return start;
	}

	public LocalDateTime getEnd() {
		return end;
	}

	public Integer getPoints() {
		return points;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setStart(LocalDateTime start) {
		this.start = start;
	}

	public void setEnd(LocalDateTime end) {
		this.end = end;
	}

	public void setPoints(Integer points) {
		this.points = points;
	}
	
	
}
