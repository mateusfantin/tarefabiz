package tarefabiz;

import java.time.LocalDateTime;
import java.util.Objects;

public class Tarefa {

	private Long id;

	private String name;

	private String description;

	private LocalDateTime start;

	private LocalDateTime end;

	private Integer points = 0;

	private Tarefa(Builder builder) throws Exception {
		this.id = builder.id;
		this.name = builder.name;
		this.description = builder.description;
		this.start = builder.start;
		this.end = builder.end;
		this.points = builder.points;

		validaTarefa();
	}

	private void validaTarefa() throws Exception {
		Objects.requireNonNull(this.name, "Name don't be null");
		Objects.requireNonNull(this.start, "Start time don't be null");
		Objects.requireNonNull(this.end, "End time don't be null");

		if(this.description != null && this.description.length() > 200) {
			throw new Exception("Description more than 200 characters");
		}

		if(this.start.isAfter(end)) {
			throw new Exception("Start date don't be after end date");
		}

		if(this.points < 0 || this.points > 100) {
			throw new Exception("Points start/end 0-100");
		}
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

		public Builder description(String description) throws Exception {
			this.description = description;
			return this;
		}

		public Builder start(LocalDateTime start) throws Exception {
			this.start = start;
			return this;
		}

		public Builder end(LocalDateTime end) throws Exception{
			this.end = end;
			return this;
		}

		public Builder points(Integer points) {
			this.points = points;
			return this;
		}

		public Tarefa build() throws Exception {
			return new Tarefa(this);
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

	public void setEnd(LocalDateTime end) {
		this.end = end;
	}

	public Integer getPoints() {
		return points;
	}

	@Override
	public String toString() {
		return "Tarefa [id=" + id + ", name=" + name + ", description=" + description + ", start=" + start + ", end="
				+ end + ", points=" + points + "]";
	}

}
