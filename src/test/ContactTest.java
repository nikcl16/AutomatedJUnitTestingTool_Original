package test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.java.model.Contact;

public class ContactTest {
	
	@Test
	public void testContact() {
		Contact c = new Contact("12345", "John", "Doe", "0123456789", "123 Main St");
		assertEquals("12345", c.getId());
		assertEquals("John", c.getFirstName());
		assertEquals("Doe", c.getLastName());
		assertEquals("0123456789", c.getPhone());
		assertEquals("123 Main St", c.getAddress());
	}

	@Test
	public void testInvalidContact() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "John", "Doe", "0123456789", "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", null, "Doe", "0123456789", "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", null, "0123456789", "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doe", null, "123 Main St");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doe", "0123456789", null);
		});
	}
	
	@Test
	public void testSettersValidation() {
		Contact c = new Contact("12345", "John", "Doe", "0123456789", "123 Main St");
		
		assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
		assertThrows(IllegalArgumentException.class, () -> c.setLastName(null));
		assertThrows(IllegalArgumentException.class, () -> c.setPhone("1234"));
		assertThrows(IllegalArgumentException.class, () -> c.setAddress(null));
	}
}