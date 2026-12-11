package main.java.model;
import java.util.HashMap;
import java.util.Map;

public class ContactService {
	
	private Map<String, Contact> contacts = new HashMap<>(); // Maps contact objects to their IDs
	
	/*
	 * Adds a new contact.
	 * 
	 * @param contact contact to be added
	 * @return 		  true if contact was added, false if ID was already used
	 */
	public boolean addContact(Contact contact) {
		// Check if ID is already used in contacts
		if (contacts.containsKey(contact.getId())) {
			return false;
		}
		contacts.put(contact.getId(), contact);
		return true;
	}
	
	/*
	 * Deletes a contact.
	 * 
	 * @param id ID of the contact to be deleted
	 * @return	 true if contact was deleted, false if contact did not exist
	 */
	public boolean deleteContact(String id) {
		return contacts.remove(id) != null;
	}
	
	/*
	 * Updates the first name of a contact.
	 * 
	 * @param id		ID of the contact to be updated
	 * @param firstName new first name
	 * @return			true if updated, false if contact does not exist
	 */
	public boolean updateFirstName(String id, String firstName) {
		Contact c = contacts.get(id);	// Contact of given ID
		if (c == null) return false;
		c.setFirstName(firstName);
		return true;
	}
	
	/*
	 * Updates the last name of a contact.
	 * 
	 * @param id	   ID of the contact to be updated
	 * @param lastName new last name
	 * @return		   true if updated, false if contact does not exist
	 */
	public boolean updateLastName(String id, String lastName) {
		Contact c = contacts.get(id);	// Contact of given ID
		if (c == null) return false;
		c.setLastName(lastName);
		return true;
	}
	
	/*
	 * Updates the phone number of a contact.
	 * 
	 * @param id	ID of the contact to be updated
	 * @param phone new phone number
	 * @return		true if updated, false if contact does not exist
	 */
	public boolean updatePhone(String id, String phone) {
		Contact c = contacts.get(id);	// Contact of given ID
		if (c == null) return false;
		c.setPhone(phone);
		return true;
	}
	
	/*
	 * Updates the address of a contact.
	 * 
	 * @param id	  ID of the contact to be updated
	 * @param address new address
	 * @return		  true if updated, false if contact does not exist
	 */
	public boolean updateAddress(String id, String address) {
		Contact c = contacts.get(id);	// Contact of given ID
		if (c == null) return false;
		c.setAddress(address);
		return true;
	}
	
	/*
	 * Returns the contact under the given ID.
	 * 
	 * @param id ID of contact to be returned
	 * @return	 contact under given ID
	 */
	public Contact getContact(String id) {
		return contacts.get(id);
	}
}