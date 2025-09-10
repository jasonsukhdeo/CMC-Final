package entities;

import java.util.List;

public class User extends Account{
	private String username;
	private String password;
	private String firstName;
	private String lastName;
	private List<University> savedSchoolList;
	public char activated; // Y or N

	public User(String username, String password, String firstName,
			String lastName, char activated, List<University> savedSchoolList) {
		this.username = username;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.activated = activated; // users always start activated UNDO: 'Y'
		this.savedSchoolList = savedSchoolList;
	}
	
	/**
	 * @return the username
	 */
	public String getUsername() {
		// NOTE: we cannot modify the username, since this is the core
		// "id" for users in the database (and must be unique)
		return username;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}



	
	// return true if the user is an admin ('a') type,
	// or false otherwise
	public boolean isAdmin() {
		return false;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**checkedUser
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param lastNcheckedUserame the lastName to set
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * @return the activated
	 */
	public char getActivated() {
		return activated;
	}

	/**
	 * @param activated the activated to set
	 */
	public void setActivated(char activated) {
		this.activated = activated;
	}

	public List<University> getSavedSchoolList() {
		return savedSchoolList;
	}



}
