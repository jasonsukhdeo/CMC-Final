package entities;

/*
 * This Class is an admin class that will perform the admin actions
 * 
 */

public class Admin extends Account{

	public Admin(String username, String password, String firstName,
			String lastName, char activated) {
		this.username = username;
		this.password = password;
		this.firstName = firstName;
		this.lastName = lastName;
		this.activated = activated;
	}


	public void setPassword(String password) {
		this.password = password;
	}
	
	public void setUserPassword(String password, User user) {
		user.setPassword(password);
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public void setUserFirstName(String firstName, User user) {
		user.setFirstName(firstName);
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public void setUserLastName(String lastName, User user) {
		user.setLastName(lastName);
	}
	
	public void activateUser(User user) {
		user.setActivated('Y');
	}
	
	public void deactivateUser(User user) {
		user.setActivated('N');
	}
	
	public boolean isAdmin() {
		return true;
	}

	public char getActivated() {
		return activated;
	}
	
	public void setActivated(char activated) {
		this.activated = activated;	
	}
	
}
