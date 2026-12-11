package main.java.model;

import java.util.HashMap;
import java.util.Map;

public class AppointmentService {
	
	private Map<String, Appointment> appts = new HashMap<>();
	
	/*
	 * Adds an appointment if it is not already added.
	 * 
	 * @param appt appointment to be added
	 * @return	   true if appointment was added, false if appointment has already been added
	 */
	public boolean addAppt(Appointment appt) {
		if (appts.containsKey(appt.getId())) {
			return false;
		}
		appts.put(appt.getId(), appt);
		return true;
	}
	
	/*
	 * Deletes an appointment.
	 * 
	 * @param id ID of appointment to be deleted
	 * @return	 true if appointment was deleted, false if appointment did not exist
	 */
	public boolean deleteAppt(String id) {
		return appts.remove(id) != null;
	}
}