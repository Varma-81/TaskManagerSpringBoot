package com.ibm.tasksmanager.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.tasksmanager.dto.CreateTaskDto;
import com.ibm.tasksmanager.dto.TaskDetailDto;
import com.ibm.tasksmanager.dto.TaskResponseDto;
import com.ibm.tasksmanager.dto.UpdateTaskDto;
import com.ibm.tasksmanager.entity.TaskEntity;
import com.ibm.tasksmanager.service.TaskService;

@RestController
@RequestMapping
public class TaskController {

	private final TaskService taskService;
	ModelMapper mapper = new ModelMapper();
	
	public TaskController(TaskService service) {
		this.taskService=service;
	}
	
	
	@GetMapping("/tasks")
	public ResponseEntity<List<TaskResponseDto>> getTasks()
	{
		return ResponseEntity.ok( taskService.getAllTasks().
				stream().
				map(task -> mapper.map(task,TaskResponseDto.class)).
				collect(Collectors.toList()));
	}
	
	@PostMapping("/tasks")
	public ResponseEntity<TaskResponseDto> addTask(@RequestBody CreateTaskDto dto)
	{
		TaskEntity taskEntity = mapper.map(dto, TaskEntity.class);
		TaskEntity saved = taskService.addTask(taskEntity);
		return ResponseEntity.ok(mapper.map(saved, TaskResponseDto.class));
	}
	
	@GetMapping("/tasks/{taskId}")
	public ResponseEntity<TaskDetailDto> getTaskById(@PathVariable int taskId)
	{
		TaskEntity task = taskService.getTaskById(taskId);
		if(task == null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(mapper.map(task,TaskDetailDto.class));
	}
	
	@PatchMapping("/tasks/{taskId}")
	public ResponseEntity<TaskDetailDto> updateTask(@PathVariable int taskId,@RequestBody UpdateTaskDto body)
	{
		TaskEntity  task = taskService.updateTask(taskId, body);
		if(task == null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(mapper.map(task,TaskDetailDto.class));
	}
	
	@DeleteMapping("/tasks/{taskId}")
	public ResponseEntity<String> deleteTask(@PathVariable int taskId)
	{
		var isDeleted = taskService.deleteTask(taskId);
		if(!isDeleted)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Task deleted successfully");

	}
}
