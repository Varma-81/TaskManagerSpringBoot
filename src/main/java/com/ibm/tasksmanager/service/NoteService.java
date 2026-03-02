package com.ibm.tasksmanager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ibm.tasksmanager.entity.NoteEntity;
import com.ibm.tasksmanager.entity.TaskEntity;
import com.ibm.tasksmanager.repo.NoteRepository;
import com.ibm.tasksmanager.repo.TaskRepository;

@Service
public class NoteService {

	private final NoteRepository noteRepository;
	private final TaskRepository taskRepository;
	
	public NoteService(NoteRepository noteRepository, TaskRepository taskRepository) {
		this.noteRepository = noteRepository;
		this.taskRepository = taskRepository;
	}
	
	
	//Getting notes for a particular tasks.
	public List<NoteEntity> getNoteForTask(int taskId)
	{
		return noteRepository.findByTask_TaskId(taskId);
	}
	
	//Adding the notes
	public NoteEntity addNoteForTask(int taskId,NoteEntity note) {
		TaskEntity task = taskRepository.findById(taskId).orElse(null);
		if(task == null)
		{
			return null;
		}
		
		note.setTask(task);
		return noteRepository.save(note);
	}
	
	public boolean  deleteNoteForTask(int taskId,int noteId)
	{
		TaskEntity task = taskRepository.findById(taskId).orElse(null);
		if(task == null)
		{
			System.out.println("BOOM");
			return false;
		}
		NoteEntity note = noteRepository.findById(noteId).orElse(null);
		if(note == null) {
			System.out.println("BOOM");
			return false;
		}
		
		if(note.getTask().getTaskId() != taskId)
		{
			System.out.println("BOOM");
			return false;
		}
		
	     noteRepository.delete(note);
	     return true;
	  
		
	}
	
	
	
	
	
}
