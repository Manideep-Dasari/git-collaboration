package bhub.Task9.Task_9.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import bhub.Task9.Task_9.model.Task9Model;

@RestController
@RequestMapping("tasks")
public class Task9Controller {
	
	private List<Task9Model> tasks = new ArrayList<Task9Model>();
	private Long counter = 1L;

	// Creating
	@PostMapping
	public Task9Model createTask(@RequestBody Task9Model task) {
		task.setId(counter++);
		tasks.add(task);
		return task;
	}

	// To Read all
	@GetMapping
	public List<Task9Model> getAllTasks() {
		return tasks;
	}

	// To Read by ID
	@GetMapping("/{id}")
	public Task9Model getTaskById(@PathVariable Long id) {
		return tasks.stream().filter(task -> task.getId().equals(id)).findFirst().orElse(null);
	}

	// To Update
	@PutMapping("/{id}")
	public Task9Model updateTask(@PathVariable Long id, @RequestBody Task9Model updatedTask) {
		for (Task9Model task : tasks) {
			if (task.getId().equals(id)) {
				task.setTitle(updatedTask.getTitle());
				task.setDescription(updatedTask.getDescription());
				return task;
			}
		}
		return null;
	}

	// To Delete
	@DeleteMapping("/{id}")
	public String deleteTask(@PathVariable Long id) {
		tasks.removeIf(task -> task.getId().equals(id));
		return "Task deleted successfully!";
	}

}
