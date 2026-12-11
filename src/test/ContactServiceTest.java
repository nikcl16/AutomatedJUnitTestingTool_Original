package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.java.model.Contact;
import main.java.model.ContactService;

public class ContactServiceTest {

	@Test
	public void testUpdateNonExistentContact() {
		ContactService service = new ContactService();
		Contact c = new Contact("12345", "John", "Doe", "0123456789", "123 Main St");
		
		assertFalse(service.updateFirstName(c.getId(), "Jane"));
		assertFalse(service.updateLastName(c.getId(), "Smith"));
		assertFalse(service.updatePhone(c.getId(), "9876543210"));
		assertFalse(service.updateAddress(c.getId(), "456 Red Ln"));
	}
	
	@Test
	public void testAddContact() {
		ContactService service = new ContactService();
		Contact c = new Contact("12345", "John", "Doe", "0123456789", "123 Main St");
		
		assertTrue(service.addContact(c));
		assertFalse(service.addContact(c));	// Duplicate ID
	}
	
	@Test
	public void testDeleteContact() {
		ContactService service = new ContactService();
		Contact c = new Contact("12345", "John", "Doe", "0123456789", "123 Main St");
		
		service.addContact(c);
		assertTrue(service.deleteContact(c.getId()));
		assertFalse(service.deleteContact(c.getId()));	// Already deleted
	}
	
	@Test
	public void testUpdateContact() {
		ContactService service = new ContactService();
		Contact c = new Contact("12345", "John", "Doe", "0123456789", "123 Main St");
		
		service.addContact(c);
		
		assertTrue(service.updateFirstName(c.getId(), "Jane"));
		assertEquals("Jane", service.getContact(c.getId()).getFirstName());
		
		assertTrue(service.updateLastName(c.getId(), "Smith"));
		assertEquals("Smith", service.getContact(c.getId()).getLastName());
		
		assertTrue(service.updatePhone(c.getId(), "9876543210"));
		assertEquals("9876543210", service.getContact(c.getId()).getPhone());
		
		assertTrue(service.updateAddress(c.getId(), "456 Red Ln"));
		assertEquals("456 Red Ln", service.getContact(c.getId()).getAddress());
	}

}
