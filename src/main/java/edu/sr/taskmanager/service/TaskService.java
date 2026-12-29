package edu.sr.taskmanager.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import edu.sr.taskmanager.model.Task;
import edu.sr.taskmanager.repository.TaskRepository;

@Service
public class TaskService {
	
private final TaskRepository taskrepository;

public TaskService(TaskRepository taskrepository) {
	this.taskrepository = taskrepository;
}

public List<Task> getAllTasks(){
	return taskrepository.findAll();
}

public Task getTaskById(long id) {
	return taskrepository.findById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found with id "+ id));			
}

public Task createTask(Task task) {
	return taskrepository.save(task);
}

public Task updateTask(Long id,Task updatedtask) {
	Task existing = getTaskById(id);
	existing.setTitle(updatedtask.getTitle());
	existing.setDescription(updatedtask.getDescription());
	existing.setCompleted(updatedtask.isCompleted());
	return taskrepository.save(existing);
}

public void deleteTask(Long id) {
	Task existing = getTaskById(id);
	taskrepository.delete(existing);
}
}
