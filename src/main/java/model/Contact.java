package main.java.model;
public class Contact {
	private final String id;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	public Contact(String id, String firstName, String lastName, String phone, String address) {
		if (id == null || id.length() > 10) {
			throw new IllegalArgumentException("Invalid ID.");
		}
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid first name.");
		}
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid last name.");
		}
		if (phone == null || phone.length() != 10) {
			throw new IllegalArgumentException("Invalid phone number.");
		}
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address.");
		}
		
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phone = phone;
		this.address = address;
	}
	
	/*
	 * Returns the contact ID.
	 * 
	 * @return contact ID
	 */
	public String getId() {
		return id;
	}
	
	/*
	 * Returns the contact first name.
	 * 
	 * @return contact first name
	 */
	public String getFirstName() {
		return firstName;
	}
	
	/*
	 * Sets a new first name if it is valid.
	 * 
	 * @param firstName new first name
	 */
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid first name.");
		}
		this.firstName = firstName;
	}
	
	/*
	 * Returns the contact last name.
	 * 
	 * @return contact last name
	 */
	public String getLastName() {
		return lastName;
	}
	
	/*
	 * Sets a new last name if it is valid.
	 * 
	 * @param lastName new last name
	 */
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid last name.");
		}
		this.lastName = lastName;
	}
	
	/*
	 * Returns the contact phone number.
	 * 
	 * @return contact phone number
	 */
	public String getPhone() {
		return phone;
	}
	
	/*
	 * Sets a new phone number if it is valid.
	 * 
	 * @param phone new phone number
	 */
	public void setPhone(String phone) {
		if (phone == null || phone.length() != 10) {
			throw new IllegalArgumentException("Invalid phone number.");
		}
		this.phone = phone;
	}
	
	/*
	 * Returns the contact address
	 * 
	 * @return contact address
	 */
	public String getAddress() {
		return address;
	}
	
	/*
	 * Sets a new address if it is valid.
	 * 
	 * @param address new address
	 */
	public void setAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid address.");
		}
		this.address = address;
	}
}