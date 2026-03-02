package com.ibm.tasksmanager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ibm.tasksmanager.dto.UpdateTaskDto;
import com.ibm.tasksmanager.entity.TaskEntity;
import com.ibm.tasksmanager.repo.TaskRepository;

@Service
public class TaskService {

	private final TaskRepository repo;

	public TaskService(TaskRepository repo) {
		this.repo = repo;
	}
	
	//Getting All Tasks
	public List<TaskEntity> getAllTasks()
	{
		return repo.findAll();
	}
	
	
	//Getting a task by id
	public TaskEntity getTaskById(int taskId)
	{
		return repo.findById(taskId).orElse(null);
	}
	
	
	//Adding a task
	public TaskEntity addTask(TaskEntity taskEntity)
	{
		if(taskEntity.getNotes() != null)
		{
			taskEntity.getNotes().forEach(note -> note.setTask(taskEntity));
		}
		
		return repo.save(taskEntity);
	}
	
	public TaskEntity updateTask(int taskId,UpdateTaskDto dto)
	{
		TaskEntity task = repo.findById(taskId).orElse(null);
		if(task == null)
		{
			return null;
		}
		
		if(dto.getDescription()!= null)
		{
			task.setDescription(dto.getDescription());
		}
		if(dto.getDeadline()!=null)
		{
			task.setDeadline(dto.getDeadline());
		}
		if(dto.getCompleted() !=null)
		{
			task.setCompleted(dto.getCompleted());
		}
		
		return repo.save(task);
	}
	
	public boolean deleteTask(int taskId)
	{
		if(!repo.existsById(taskId))
		{
			return false;
		}
		repo.deleteById(taskId);
		return true;
	}
	
}
