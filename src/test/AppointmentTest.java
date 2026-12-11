package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.java.model.Appointment;
import java.util.Date;

class AppointmentTest {

	@Test
	void testAppointment() {
		Date validDate = new Date(2025, 11, 1);
		Appointment a = new Appointment("12345", validDate, "Orthodontist appointment");
		
		assertEquals("12345", a.getId());
		assertEquals(validDate, a.getDate());
		assertEquals("Orthodontist appointment", a.getDesc());
	}
	
	@Test
	void testInvalidAppointment() {
		Date validDate = new Date(2025, 11, 1);
		
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(null, validDate, "Orthodontist appointment");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345", null, "Orthodontist appointment");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345", validDate, null);
		});
	}

}
