package com.ibm.tasksmanager.dto;

import java.util.Date;

public class TaskResponseDto {
	
	private int id;
	private String title;
	private String description;
	private Date deadline;
	private boolean completed;
	
	public TaskResponseDto() {
		// TODO Auto-generated constructor stub
	}
	
	public TaskResponseDto(int id, String title, String description, Date deadline, boolean completed) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.deadline = deadline;
		this.completed = completed;
	}





	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
	
	
	
}
