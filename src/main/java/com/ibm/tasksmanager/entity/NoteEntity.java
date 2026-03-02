package com.ibm.tasksmanager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "notes")
public class NoteEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int noteId;
	
	private String title;
	
	private String body;
	
	@ManyToOne
	@JoinColumn(name="taskId")
	@JsonIgnore
	private TaskEntity task;
	
	
	public NoteEntity() {
		// TODO Auto-generated constructor stub
	}
	
	
	public NoteEntity(int noteId, String title, String body, TaskEntity task) {
		this.noteId = noteId;
		this.title = title;
		this.body = body;
		this.task = task;
	}



	public int getNoteId() {
		return noteId;
	}

	public void setNoteId(int noteId) {
		this.noteId = noteId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

	public TaskEntity getTask() {
		return task;
	}

	public void setTask(TaskEntity task) {
		this.task = task;
	}
	
	
	
}
