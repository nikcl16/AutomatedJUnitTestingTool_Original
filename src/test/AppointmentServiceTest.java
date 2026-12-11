package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.java.model.Appointment;
import main.java.model.AppointmentService;
import java.util.Date;

class AppointmentServiceTest {
	
	@Test
	void testAddAppt() {
		Date validDate = new Date(2025, 11, 1);
		Appointment a = new Appointment("12345", validDate, "Orthodontist appointment");
		AppointmentService service = new AppointmentService();
		
		assertTrue(service.addAppt(a));
		assertFalse(service.addAppt(a));	// Already added
	}
	
	@Test
	void testDeleteAppt() {
		Date validDate = new Date(2025, 11, 1);
		Appointment a = new Appointment("12345", validDate, "Orthodontist appointment");
		AppointmentService service = new AppointmentService();
		
		service.addAppt(a);
		assertTrue(service.deleteAppt(a.getId()));
		assertFalse(service.deleteAppt(a.getId()));	// Already deleted
	}

}
