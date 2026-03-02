package com.ibm.tasksmanager.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.tasksmanager.dto.NoteDto;
import com.ibm.tasksmanager.entity.NoteEntity;
import com.ibm.tasksmanager.service.NoteService;


@RestController
@RequestMapping("task/{taskId}/notes")
public class NoteController {

	private final NoteService noteService;
	ModelMapper mapper = new ModelMapper();

	public NoteController(NoteService noteService) {
		this.noteService = noteService;
	}
	
	@GetMapping
	public ResponseEntity<List<NoteEntity>> getNoteForTask(@PathVariable Integer taskId)
	{
		var notes = noteService.getNoteForTask(taskId);
		if(notes == null)
		{
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok(notes);
	}
	
	@PostMapping
	public ResponseEntity<NoteEntity> addNoteForTask(@PathVariable Integer taskId,@RequestBody NoteDto body)
	{
		var note = noteService.addNoteForTask(taskId,mapper.map(body,NoteEntity.class));
		if(note == null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(note);
	}
	
	@DeleteMapping("/{noteId}")
	public ResponseEntity<String> deleteNoteForTask(@PathVariable Integer taskId,@PathVariable Integer noteId)
	{
		var isDeleted = noteService.deleteNoteForTask(taskId,noteId);
		if(!isDeleted)
		{
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok("Note deleted successfully");
	}
	
	
}
