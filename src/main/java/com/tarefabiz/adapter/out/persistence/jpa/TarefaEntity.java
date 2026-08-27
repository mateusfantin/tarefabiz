package com.tarefabiz.adapter.out.persistence.jpa;

import java.time.LocalDateTime;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table
@Entity
public class TarefaEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(length = 100)
	private String name;

	@Column(length = 200)
	private String description;

	@Column(name = "dat_start")
	private LocalDateTime start;

	@Column(name = "dat_end")
	private LocalDateTime end;

	@Column(length = 3)
	private Integer points;

	private TarefaEntity(Builder builder) {
		this.id = builder.id;
		this.name = builder.name;
		this.description = builder.description;
		this.start = builder.start;
		this.end = builder.end;
		this.points = builder.points;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {

		private Long id;
		private String name;
		private String description;
		private LocalDateTime start;
		private LocalDateTime end;
		private Integer points = 0;

		public Builder id(Long id) {
			this.id = id;
			return this;
		}

		public Builder name(String name) {
			this.name = name;
			return this;
		}

		public Builder description(String description) {
			this.description = description;
			return this;
		}

		public Builder start(LocalDateTime start) {
			this.start = start;
			return this;
		}

		public Builder end(LocalDateTime end) {
			this.end = end;
			return this;
		}

		public Builder points(Integer points) {
			this.points = points;
			return this;
		}

		public TarefaEntity build() {
			return new TarefaEntity(this);
		}
	}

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

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TarefaEntity other = (TarefaEntity) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "Tarefa [id=" + id + ", name=" + name + ", description=" + description + ", start=" + start + ", end="
				+ end + ", points=" + points + "]";
	}

}
