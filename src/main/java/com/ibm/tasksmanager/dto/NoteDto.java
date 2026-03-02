package com.ibm.tasksmanager.dto;

public class NoteDto {
	private String title;
	private String body;
	
	public NoteDto() {
		// TODO Auto-generated constructor stub
	}

	public NoteDto(String title, String body) {
		
		this.title = title;
		this.body = body;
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

}
