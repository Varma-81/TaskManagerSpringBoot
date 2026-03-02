package com.ibm.tasksmanager.dto;

import java.util.Date;
import java.util.List;

public class CreateTaskDto {
	private String title;
	private String description;
	private Date deadline;
	private List<NoteDto> notes;
	
	
	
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
	public List<NoteDto> getNotes() {
		return notes;
	}
	public void setNotes(List<NoteDto> notes) {
		this.notes = notes;
	}
	
	
}
