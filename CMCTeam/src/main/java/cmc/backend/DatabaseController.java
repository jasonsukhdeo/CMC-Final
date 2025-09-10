package cmc.backend;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import cmc.CMCException;
import dblibrary.project.csci230.*;
import entities.Account;
import entities.Admin;
import entities.University;
import entities.User;
import entities.UserSchool;

/**
 * The DatabaseController class is the primary interaction class with the
 * database library.  It currently just calls the lower-level methods and
 * forwards the result (possibly throwing some exceptions along the way).
 * 
 * @author Sally Sparrow
 */
public class DatabaseController {
	public UniversityDBLibrary database;
	
	
	public boolean editUniversity(University university) throws CMCException {
       
   
        int addResult = this.database.university_editUniversity(
            university.getSchool(),
            university.getState(),
            university.getLocation(),
            university.getControl(),
            university.getNumberOfStudents(),
            university.getPercentFemales(),
            university.getSATVerbal(),
            university.getSATMath(),
            university.getExpenses(),
            university.getPercentFinancialAid(),
            university.getNumberOfApplicants(),
            university.getPercentAdmitted(),
            university.getPercentEnrolled(),
            university.getAcademicsScale(),
            university.getSocialScale(),
            university.getQualityOfLifeScale()
        );
        if (addResult == -1) {
			throw new CMCException("Error adding user to the DB");
		}
		else {
			return true;
		}	
       
    }

	// The default constructor that connects to the underlying
	// UniversityDBLibrary object using your team's info.
	public DatabaseController() {
		this.database = new UniversityDBLibrary("hardcode", "Csci230$");
	}

	/**
	 * add a user to the database
	 * 
	 * @param user as Account as user being added
	 * @return boolean as whether the user was added
	 * @throws CMCException if a DB error occurs
	 */
	public boolean addUser(Account user) throws CMCException {
		int result;
		
		if (user.isAdmin()) {
			result = this.database.user_addUser(user.getFirstName(), user.getLastName(), user.getUsername(), user.getPassword(), 'a');
		}
		else {
			result = this.database.user_addUser(user.getFirstName(), user.getLastName(), user.getUsername(), user.getPassword(), 'u');
		}
		
		if (result == -1) {
			throw new CMCException("Error adding user to the DB");
		}
		else {
			return true;
		}
	}
	
	/**
	 * @param school
	 * @param state
	 * @param location
	 * @param control
	 * @param numberOfStudents
	 * @param percentFemales
	 * @param SATVerbal
	 * @param SATMath
	 * @param expenses
	 * @param percentFinancialAid
	 * @param numberOfApplicants
	 * @param percentAdmitted
	 * @param percentEnrolled
	 * @param academicsScale
	 * @param socialScale
	 * @param qualityOfLifeScale
	 * @return
	 * @throws CMCException
	 */
	public boolean addUniversity(University university) throws CMCException {
		
		int result = this.database.university_addUniversity(
			university.getSchool(),
			university.getState(),
			university.getLocation(),
			university.getControl(),
			university.getNumberOfStudents(),
			university.getPercentFemales(),
			university.getSATVerbal(),
			university.getSATMath(),
			university.getExpenses(),
			university.getPercentFinancialAid(),
			university.getNumberOfApplicants(),
			university.getPercentAdmitted(),
			university.getPercentEnrolled(),
			university.getAcademicsScale(),
			university.getSocialScale(),
			university.getQualityOfLifeScale()
		);
		
		if (result == -1) {
			throw new CMCException("Error adding user to the DB");
		}
		else {
			return true;
		}	
	}
	public boolean removeUniversity(String schoolName) throws CMCException {
		int result = this.database.university_deleteUniversity(schoolName);
		if (result != 1) {
			throw new CMCException("Error removing university from the database");
		}
		return true;
	}
	
	/**
	 * remove a user from the database
	 * 
	 * @param username as String as the username of the user to be removed
	 * @return boolean as whether the user was deleted
	 * @throws CMCException if a DB error occurs
	 */
	public boolean removeUser(String username) throws CMCException {
		
		//delete all the saved schools of the user you want to delete
		String[][] schoolList = this.database.user_getUsernamesWithSavedSchools();
		for (int i = 0; i < schoolList.length; i++) {
			String[] school = schoolList[i];
			if (school[0].equals(username)) {
				this.database.user_removeSchool(username, school[1]);
			}
		}
		//delete user
		int result = this.database.user_deleteUser(username);
		if (result != 1) {
			throw new CMCException("Error removing user from the DB.  Not present?  DB error?");
		}
		else {
			return true;
		}
	}
	
	/**
	 * get a user from the DB; null if not in DB
	 * 
	 * @param username as String as the username of the user to be got
	 * @return Account as the Account of the user that was got
	 */
	public Account getUser(String username) {
		Account actualUser;
		String[][] databaseUserStrings = this.database.user_getUsers();
		String[] userData = null;
		
		for (String[] singleUser : databaseUserStrings) {
			String thisUsername = singleUser[2];
			if (thisUsername.equals(username)) {
				userData =  singleUser;
				break;
			}
		}
			if (userData == null)
				return null;

			else if (userData[4].charAt(0) == 'a') {
				actualUser = new Admin(userData[2], userData[3], userData[0],
						userData[1], userData[5].charAt(0));
			}
			else {
				actualUser = new User(userData[2], userData[3], userData[0],
						userData[1], userData[5].charAt(0),getSavedSchoolsWithInfo(userData[2]) );
			}
		return actualUser;
	}
	
	/**
	 * get the list of all the users in the DB
	 * 
	 * @return List<Account> as the list of all users in the DB
	 */
	public List<Account> getAllUsers() {
		String[][] dbUserList = this.database.user_getUsers();
		
		ArrayList<Account> result = new ArrayList<Account>();
		for (String[] user : dbUserList) {
			Account u = getUser(user[2]);
			result.add(u);
		}
		
		return result;
	}
	
	/**
     * get the list of emphasis areas for a specific university
     * 
     * @param schoolName Name of the university
     * @return List of emphasis area names (empty list if none exist)
     */
    public List<String> getUniversityEmphases(String schoolName) {
        String[][] allEmphases = this.database.university_getNamesWithEmphases();
        List<String> universityEmphases = new ArrayList<>();
        
        if (allEmphases != null) {
            for (String[] emphasis : allEmphases) {
                if (emphasis[0].equals(schoolName)) {
                    universityEmphases.add(emphasis[1]);
                }
            }
        }
        
        return universityEmphases;
    }
	
	/**
	 * save a school to a particular user's list
	 * 
	 * @param username as String as the username of the user that is saving a school
	 * @param schoolName as String as the name of the school being saved
	 * @return boolean as whether the school was saved
	 */
	//       "updating" a user in the DB.
	public boolean saveSchool(String username, String schoolName) {
		int result = this.database.user_saveSchool(username, schoolName);
		if (result != 1) {
			throw new Error("Error saving school to user in the DB.  Already present?  DB error?");
		}
		else {
			return true;
		}
	}
	
	/**
	 * edit the data of a user in the DB
	 * 
	 * @param loggedInUser as User as the user being edited
	 * @return boolean as whether the user was edited
	 * @throws CMCException if a DB error occurs
	 */
	public boolean editUser(Account loggedInUser) throws CMCException {
		char type;
		if(loggedInUser.isAdmin()) {
			type = 'a';
		}
		else {
			type = 'u';
		}
		
		int result = this.database.user_editUser(loggedInUser.getUsername(), loggedInUser.getFirstName(), loggedInUser.getLastName(),
				loggedInUser.getPassword(), type, loggedInUser.getActivated());
		if (result == -1) {
			throw new CMCException("Error editing user in the DB");
		}
		else {
			return true;
		}
	}
	
	/**
	 * get the list of all the schools in the DB
	 * 
	 * @return List<University> as the list of all the schools in the DB
	 */
	public List<University> getAllUniversities() {
		String[][] universityLibrary = this.database.university_getUniversities();
		List<University> allUniversities = new ArrayList<University>();
		for (String[] university : universityLibrary) {
			University u = new University(university[0], university[1], university[2], 
					university[3], Integer.parseInt(university[4]), Double.parseDouble(university[5]), Double.parseDouble(university[6]), 
					Double.parseDouble(university[7]), Double.parseDouble(university[8]), Double.parseDouble(university[9]), 
					Integer.parseInt(university[10]), Double.parseDouble(university[11]), Double.parseDouble(university[12]), 
					Integer.parseInt(university[13]), Integer.parseInt(university[14]), Integer.parseInt(university[15]));
			allUniversities.add(u);
		}
		return allUniversities;
	}
	
	/**
	 * get a University object by its name
	 * 
	 * @param schoolName as String as the name of the University to be got
	 * @return University as the school that was got
	 */
	public University getUniversityByName(String schoolName) {
		List<University> allUniversities = getAllUniversities();
		if (allUniversities == null) return null;
		
		for (University university : allUniversities) {
			if (university.getSchool().equals(schoolName)) {
				return university;
			}
		}
		return null;
	}
	
	/**
	 * get a list of the Universities a particular User has saved
	 * 
	 * @param username as String as the username of the user getting their saved schools
	 * @return List<University> as the list of schools the user saved
	 */
	public List<University> getSavedSchoolsWithInfo(String username) {
		String[][] dbMapping = this.database.user_getUsernamesWithSavedSchools();

 		List<University> savedSchools = new ArrayList<University>();
 		
 		//formatter to switch String into LocalDate; courtesy of chatGPT
 		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US);
 		
 		for (String[] school : dbMapping) {
 			if (school[0].equals(username)) {
 				
 				//format parse courtesy of chatGPT
 				UserSchool userSchool = new UserSchool(getUniversityByName(school[1]), LocalDate.parse(school[2].substring(0, 10), formatter));
 				savedSchools.add(userSchool);
 			}
 		}
 		
 		return savedSchools;
 	}

	
	/**
	 * deactivate a user
	 * 
	 * @param username as String as the username of the user to be deactivated
	 * @return boolean as whether the user was deactivated
	 * @throws CMCException if a DB error occurs
	 */
	public boolean deactivateUser(String username) throws CMCException {
		Account theUser = getUser(username);
		if (theUser == null) {
			throw new CMCException("User not found: " + username);
		}
		
		// Get the user's type from the database
		String[][] allUsers = this.database.user_getUsers();
		char type = 'u'; // default type if not found
		for (String[] user : allUsers) {
			if (user[2].equals(username)) {
				type = user[4].charAt(0);
				break;
			}
		}
		
		int result = this.database.user_editUser(
			theUser.getUsername(),
			theUser.getFirstName(), 
			theUser.getLastName(),
			theUser.getPassword(), 
			type, 
			'N'
		);
		
		if (result == -1) {
			throw new CMCException("Error deactivating user in the database");
		}
		
		return true;
	}
	
	public boolean activateUser(String username) throws CMCException {
		Account theUser = getUser(username);
		if (theUser == null) {
			throw new CMCException("User not found: " + username);
		}
		
		// Get the user's type from the database
		String[][] allUsers = this.database.user_getUsers();
		char type = 'u'; // default type if not found
		for (String[] user : allUsers) {
			if (user[2].equals(username)) {
				type = user[4].charAt(0);
				break;
			}
		}
		
		int result = this.database.user_editUser(
			theUser.getUsername(),
			theUser.getFirstName(), 
			theUser.getLastName(),
			theUser.getPassword(), 
			type, 
			'Y'
		);
		
		if (result == -1) {
			throw new CMCException("Error activating user in the database");
		}
		
		return true;
	}
	/**
	 * remove a school from a user's list of saved schools
	 * 
	 * @param username as String as the username of the user
	 * @param schoolName as String as the name of the school that will be removed
	 * @return boolean as whether the school was removed
	 * @throws CMCException if a DB error occurs
	 */
	public boolean removeSavedSchool(String username, String schoolName) throws CMCException {
		int result = this.database.user_removeSchool(username, schoolName);
		if (result != 1) {
			throw new CMCException("Error removing school from user's saved list");
		}
		return true;
	}
	
}