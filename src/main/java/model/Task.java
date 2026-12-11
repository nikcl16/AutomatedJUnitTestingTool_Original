package main.java.model;

public class Task {
	
	private final String id;
	private String name;
	private String desc;
	
	public Task(String id, String name, String desc) {
		if (id == null || id.length() > 10) {
			throw new IllegalArgumentException("Invalid ID.");
		}
		if (name == null || name.length() > 20) {
			throw new IllegalArgumentException("Invalid name.");
		}
		if (desc == null || desc.length() > 50) {
			throw new IllegalArgumentException("Invalid description.");
		}
		
		this.id = id;
		this.name = name;
		this.desc = desc;
	}
	
	/*
	 * Returns the task ID.
	 * 
	 * @return task ID
	 */
	public String getId() {
		return id;
	}
	
	/*
	 * Returns the task name.
	 * 
	 * @return task name
	 */
	public String getName() {
		return name;
	}
	
	/*
	 * Sets a new name for the task if it is valid.
	 * 
	 * @param name new name
	 */
	public void setName(String name) {
		if (name == null || name.length() > 20) {
			throw new IllegalArgumentException("Invalid name.");
		}
		this.name = name;
	}
	
	/*
	 * Returns the task description.
	 * 
	 * @return task description
	 */
	public String getDesc() {
		return desc;
	}
	
	/*
	 * Sets a new description for the task if it is valid.
	 * 
	 * @param desc new description
	 */
	public void setDesc(String desc) {
		if (desc == null || desc.length() > 50) {
			throw new IllegalArgumentException("Invalid description.");
		}
		this.desc = desc;
	}
}