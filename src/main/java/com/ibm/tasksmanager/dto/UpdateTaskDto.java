package com.ibm.tasksmanager.dto;

import java.util.Date;

public class UpdateTaskDto {
	private String description;
	private Date deadline;
	private Boolean completed;
	
	public UpdateTaskDto() {
		// TODO Auto-generated constructor stub
	}
	
	
	public UpdateTaskDto(String description, Date deadline, Boolean completed) {
		super();
		this.description = description;
		this.deadline = deadline;
		this.completed = completed;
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


	public Boolean getCompleted() {
		return completed;
	}


	public void setCompleted(Boolean completed) {
		this.completed = completed;
	}
	
	
	
}
