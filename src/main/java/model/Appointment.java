package main.java.model;

import java.util.Date;

public class Appointment {
	private final String id;
	private Date date;
	private String desc;
	
	public Appointment (String id, Date date, String desc) {
		if (id == null || id.length() > 10) {
			throw new IllegalArgumentException("Invalid ID.");
		}
		if (date == null || date.before(new Date())) {
			throw new IllegalArgumentException("Invalid date.");
		}
		if (desc == null || desc.length() > 50) {
			throw new IllegalArgumentException("Invalid description.");
		}
		
		this.id = id;
		this.date = date;
		this.desc = desc;
	}
	
	/*
	 * Returns the appointment ID.
	 * 
	 * @return appointment ID
	 */
	public String getId() {
		return id;
	}
	
	/*
	 * Returns the appointment date.
	 * 
	 * @return appointment date
	 */
	public Date getDate() {
		return date;
	}
	
	/*
	 * Returns the appointment description.
	 * 
	 * @return appointment description
	 */
	public String getDesc() {
		return desc;
	}
}