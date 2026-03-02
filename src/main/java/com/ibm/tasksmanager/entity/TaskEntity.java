package com.ibm.tasksmanager.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="tasks")
public class TaskEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int taskId;
	
	private String title;
	
	private String description;
	
	private Date deadline;
	
	private boolean completed;
	
	@OneToMany(mappedBy = "task",cascade = CascadeType.ALL,orphanRemoval = true)
	private List<NoteEntity> notes;

	public TaskEntity() {
		// TODO Auto-generated constructor stub
	}
	
	
	
	public TaskEntity(int taskId, String title, String description, Date deadline, boolean completed,
			List<NoteEntity> notes) {
		super();
		this.taskId = taskId;
		this.title = title;
		this.description = description;
		this.deadline = deadline;
		this.completed = completed;
		this.notes = notes;
	}



	public int getTaskId() {
		return taskId;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getDeadline() {
		return deadline;
	}

	public void setDeadline(Date deadline) {
		this.deadline = deadline;
	}

	public boolean isCompleted() {
		return completed;
	}

	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	public List<NoteEntity> getNotes() {
		return notes;
	}

	public void setNotes(List<NoteEntity> notes) {
		this.notes = notes;
	}
	
	
	
	
}
