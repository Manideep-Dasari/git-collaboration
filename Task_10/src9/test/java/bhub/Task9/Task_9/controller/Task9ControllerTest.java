package bhub.Task9.Task_9.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.PostMapping;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import bhub.Task9.Task_9.model.Task9Model;

@SpringBootTest
@AutoConfigureMockMvc
public class Task9ControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	// POST - To Create Task
	@Test
	void testCreateTask() throws Exception {
		String taskJson = objectMapper.writeValueAsString(
				new Task9Model(1L, "Learn Spring Boot", "Build REST API"));

		mockMvc.perform(post("/tasks")
				.contentType(MediaType.APPLICATION_JSON)
				.content(taskJson))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("Learn Spring Boot"));
	}
	
	// GET - To Fetch All Tasks
	@Test
	void testGetAllTasks() throws Exception {
		mockMvc.perform(get("/tasks"))
		        .andExpect(status().isOk());
	}
	
	// GET - Fetch by ID
	@Test
	void testGetTaskById() throws Exception {
		mockMvc.perform(get("/tasks/1"))
		        .andExpect(status().isOk());
	}
	
	// PUT - To Update Task
	@Test
	void testUpdateTask() throws Exception {
		String updatedTasKJson = objectMapper.writeValueAsString(
				new Task9Model(1L, "Updated Task", "Updated Description"));
		
		mockMvc.perform(put("/tasks/1")
				.contentType(MediaType.APPLICATION_JSON)
				.content(updatedTasKJson))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("Updated Task"));
	}
	
	// DELETE - To Remove Task
	@Test
	void testDeleteTask() throws Exception {
		mockMvc.perform(delete("/tasks/1"))
		       .andExpect(status().isOk())
		       .andExpect(content().string("Task deleted successfully!"));
	}

}
