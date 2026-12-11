package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.java.model.*;

class TaskTest {

	@Test
	void testTaskCreation() {
		Task t = new Task("12345", "Get groceries", "Go to the store and get flour, eggs, and milk.");
		assertEquals("12345", t.getId());
		assertEquals("Get groceries", t.getName());
		assertEquals("Go to the store and get flour, eggs, and milk.", t.getDesc());
	}
	
	@Test
	void testInvalidId() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task(null, "Get groceries", "Go to the store and get flour, eggs, and milk.");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345678901", "Get groceries", "Go to the store and get flour, eggs, and milk.");
		});
	}
	
	@Test
	void testInvalidName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345", null, "Go to the store and get flour, eggs, and milk.");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345", "Get groceries at the supermarket", "Go to the store and get flour, eggs, and milk.");
		});
	}
	
	@Test
	void testInvalidDesc() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345", "Get groceries", null);
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345", "Get groceries", "Go to the store and get flour, eggs, milk, butter, sugar, cereal, and bread.");
		});
	}
	
	@Test
	void testSetters() {
		Task t = new Task("12345", "Get groceries", "Go to the store and get flour, eggs, and milk.");
		
		t.setName("Groceries");
		assertEquals("Groceries", t.getName());
		
		t.setDesc("Get flour, eggs, and milk at the store.");
		assertEquals("Get flour, eggs, and milk at the store.", t.getDesc());
	}
	
	@Test
	void testSettersValidation() {
		Task t = new Task("12345", "Get groceries", "Go to the store and get flour, eggs, and milk.");
		
		assertThrows(IllegalArgumentException.class, () -> t.setName(null));
		assertThrows(IllegalArgumentException.class, () -> t.setName("Get groceries at the supermarket"));
		assertThrows(IllegalArgumentException.class, () -> t.setDesc(null));
		assertThrows(IllegalArgumentException.class, () -> t.setDesc("Go to the store and get flour, eggs, milk, butter, sugar, cereal, and bread."));
	}

}