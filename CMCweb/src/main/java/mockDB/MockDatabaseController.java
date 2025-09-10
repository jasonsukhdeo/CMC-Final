package mockDB;

import java.util.ArrayList;
import java.util.List;

import cmc.backend.DatabaseController;
import entities.Account;
import entities.University;

public class MockDatabaseController extends DatabaseController {
	
	private List<Account> users;
	private List<University> schools;
	
	/**
	 * @param users
	 * @param schools
	 */
	public MockDatabaseController() {
		this.users = new ArrayList<Account>();
		this.schools = new ArrayList<University>();
	}
	
	// add a user to the db
	public boolean addUser(Account theUser) {
		this.users.add(theUser);
		return true;
	}

	// get the list of all the users in the DB
	public List<Account> getAllUsers() {
		List<Account> result = this.users;
		return result;
	}
		
	// remove a user from the db
	public boolean removeUser(String username) {
		Account user = getUser(username);
		this.users.remove(user);
		return true;
	}
			
	// get a user; null if not in DB
	public Account getUser(String username) {

		for (Account singleUser : users) {
			if (singleUser.getUsername().equals(username)) {
				return singleUser;
			}
		}

		return null;
	}
	
	//deactivate a user
	public boolean deactivateUser(String username) {
		Account user = getUser(username);
		user.setActivated('N');
		return true;
	}
	
}
