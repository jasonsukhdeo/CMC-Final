package cmc.backend;

import java.util.List;
import cmc.CMCException;
import entities.Account;

public class AccountController {
	private DatabaseController myDBController;
	
	// Construct a SystemController using the basic (no parameter)
	// DatabaseController as the underlying database access.
	public AccountController() {
		this.myDBController = new DatabaseController();
	}
	
	/**
	 * Inject a compatible DatabaseController object (generally a sub-class
	 * designed to be used as a mock) in place of the underlying
	 * DatabaseController object.  This method should only be used for testing
	 * in environments where access to the actual database is impossible
	 * (like a remote integration testing server).
	 * 
	 * @param newDBC the mocked DatabaseController object
	 */
	public void injectMock(DatabaseController newDBC) {
		this.myDBController = newDBC;
	}
	
	/**
	 * Verify whether the username and password provided match a user in the
	 * database.  Return a Boolean indicating yes or no.
	 * 
	 * @param username the username to check
	 * @param password the password to check for matching the username
	 * @return the matching User object if the username and password match
	 * a database entry, or null otherwise
	 */
	public Account login(String username, String password) {
		Account theUser = this.myDBController.getUser(username);
		
		if (theUser == null)
			return null;
		if (theUser.getActivated() != 'Y' || !theUser.getPassword().equals(password)) {
			return null;
		}
		else {
			return theUser;
		}
	}

	// this ADMIN ONLY method returns the list of all the users (and their data)
	public List<Account> getAllUsers() {
		List<Account> usersList = this.myDBController.getAllUsers();
		return usersList;
	}
	
	// this ADMIN ONLY method attempts to add a user to the database with the
	// provided details
	public boolean addUser(Account user) throws CMCException {
		try {
			return this.myDBController.addUser(user);
		} catch (CMCException e) {
			throw new CMCException("Could not add user to datebase");
		}
	}
	
	
	// this ADMIN ONLY method attempts to remove a user from the database
	// based on the provided username
	public boolean removeUser(String username) throws CMCException {
		try {
			return this.myDBController.removeUser(username);
		} catch (CMCException e) {
			throw new CMCException("Could not remove user to datebase");
		}
	}
	public boolean deactivateUser(String username) throws CMCException {
			Account user = this.myDBController.getUser(username);
			if (user == null) {
				throw new CMCException("User not found: " + username);
			}
			return this.myDBController.deactivateUser(username);
		
	}
	

	public boolean activateUser(String username) throws CMCException {

			Account user = this.myDBController.getUser(username);
			if (user == null) {
				throw new CMCException("User not found: " + username);
			}
			return this.myDBController.activateUser(username);
		
	}
	public boolean editProfile(Account loggedInUser, String firstName, String lastName, String password) {
		loggedInUser.setFirstName(firstName);
		loggedInUser.setLastName(lastName);
		loggedInUser.setPassword(password);
		try {
			return this.myDBController.editUser(loggedInUser);
		} catch (CMCException e) {
			// Don't print in the "backend" classes!  Throw this exception up to the UI, who can do the printing!

			return false;
	}
		
		
	}
}

