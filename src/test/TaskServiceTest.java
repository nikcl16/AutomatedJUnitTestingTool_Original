package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.java.model.*;

class TaskServiceTest {

	@Test
	void testAddTask() {
		TaskService service = new TaskService();
		Task t = new Task("12345", "Get groceries", "Go to the store and get flour, eggs, and milk.");
		
		assertTrue(service.addTask(t));
		assertFalse(service.addTask(t));	// Duplicate ID
	}
	
	@Test
	void testDeleteTask() {
		TaskService service = new TaskService();
		Task t = new Task("12345", "Get groceries", "Go to the store and get flour, eggs, and milk.");
		
		service.addTask(t);
		assertTrue(service.deleteTask(t.getId()));
		assertFalse(service.deleteTask(t.getId()));	// Already deleted
	}
	
	@Test
	void testUpdateTask() {
		TaskService service = new TaskService();
		Task t = new Task("12345", "Get groceries", "Go to the store and get flour, eggs, and milk.");
		
		service.addTask(t);
		assertTrue(service.updateName(t.getId(), "Groceries"));
		assertTrue(service.updateDesc(t.getId(), "Get flour, eggs, and milk at the store."));
	}
	
	@Test
	void testUpdateNonexistentTask() {
		TaskService service = new TaskService();
		Task t = new Task("12345", "Get groceries", "Go to the store and get flour, eggs, and milk.");
		
		assertFalse(service.updateName(t.getId(), "Groceries"));
		assertFalse(service.updateDesc(t.getId(), "Get flour, eggs, and milk at the store."));
	}

}
