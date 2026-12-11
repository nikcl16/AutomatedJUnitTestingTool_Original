package main.java.model;

import java.util.HashMap;
import java.util.Map;

public class TaskService {
	
	private Map<String, Task> tasks = new HashMap<>();
	
	/*
	 * Adds a task if it is not already added.
	 * 
	 * @param task task to be added
	 * @return	   true if task was added, false if task has already been added
	 */
	public boolean addTask(Task task) {
		if (tasks.containsKey(task.getId())) {
			return false;
		}
		tasks.put(task.getId(), task);
		return true;
	}
	
	/*
	 * Deletes a task.
	 * 
	 * @param id ID of task to be deleted
	 * @return	 true if task was deleted, false if task did not exist
	 */
	public boolean deleteTask(String id) {
		return tasks.remove(id) != null;
	}
	
	/*
	 * Updates a task name if it exists.
	 * 
	 * @param id   ID of task to be updated
	 * @param name new name
	 * @return 	   true if name was updated, false if task does not exist
	 */
	public boolean updateName(String id, String name) {
		Task t = tasks.get(id);
		if (t == null) return false;	// If task does not exist
		t.setName(name);
		return true;
	}
	
	/*
	 * Updates a task description if it exists.
	 * 
	 * @param id   ID of task to be updated
	 * @param name new description
	 * @return 	   true if description was updated, false if task does not exist
	 */
	public boolean updateDesc(String id, String desc) {
		Task t = tasks.get(id);
		if (t == null) return false;	// If task does not exist
		t.setDesc(desc);
		return true;
	}
}