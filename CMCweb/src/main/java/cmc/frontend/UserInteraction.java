package cmc.frontend;

import java.util.List;
import java.util.Scanner;

import cmc.CMCException;
import cmc.backend.AccountController;
import cmc.backend.SearchController;
import cmc.backend.UniversityController;
import entities.Account;
import entities.Admin;
import entities.University;
import entities.User;


public class UserInteraction {
	
	private Account loggedInUser;
	
	private AccountController theAccountController;
	private SearchController theSearchController;
	private UniversityController theUniversityController;
	
	// Construct a UserInteraction using the basic (no parameter)
	// SystemController as the single underlying controller object.
	//       into multiple classes for better organization of functionalities.
	public UserInteraction() {
		this.theAccountController = new AccountController();
		this.theSearchController = new SearchController();
		this.theUniversityController = new UniversityController();
		this.loggedInUser = null;	
	}

	// attempt to login, print message, and return success or failure
	public boolean login(String username, String password) {
		Account result = this.theAccountController.login(username, password);
		if (result != null) {
			System.out.println(result.getFirstName());
			System.out.println("Login successful!");
			this.loggedInUser = result;
			return true;
		}
		else {
			System.out.println("Login failed!  Incorrect username or password.");
			this.loggedInUser = null;
			return false;
		}
	}
	
	// returns true if there is a user to log out, otherwise false
	public boolean logout() {
		if (this.loggedInUser == null) {
			return false;
		}
		else {
			this.loggedInUser = null;
			return true;
		}
	}
	
	// for admins, this gets the list of all users in the system
	public List<Account> getAllUsers() {
		return this.theAccountController.getAllUsers();
	}
	
	// ask the admin for details and then attempt to add a user to the
	// database
	public boolean addUser(Scanner s) throws CMCException {
		System.out.print("Username: ");
		String username = s.nextLine();
		System.out.print("Password: ");
		String password = s.nextLine();
		System.out.print("First Name: ");
		String firstName = s.nextLine();
		System.out.print("Last Name: ");
		String lastName = s.nextLine();
		System.out.print("Admin? (Y or N): ");
		boolean isAdmin = false;
		if (s.nextLine().trim().equalsIgnoreCase("y"))
			isAdmin = true;

		if (isAdmin) {
			Admin user = new Admin(username, password, firstName, lastName, 'y');
			return this.theAccountController.addUser(user);
		}
		else {
			User user = new User(username, password, firstName, lastName, 'y', null);
			return this.theAccountController.addUser(user);
		}
	}
	
	// ask the admin for a username and then remove that user from the
	// database
	public boolean removeUser(Scanner s) throws CMCException {
		System.out.print("Enter user #: ");
		int idx = s.nextInt() - 1;
		s.nextLine();
		
		//get the username of the user in the specified index position
		List<Account> usernames = getAllUsers();
		Account remove_user = usernames.get(idx);
		String username = remove_user.getUsername();

		return this.theAccountController.removeUser(username);
	}
	
	public List<University> search(Scanner s) {
		System.out.print("State (leave blank to not search by this criterion): ");
		String state = s.nextLine();
		
		System.out.print("Location (URBAN, SUBURBAN, RURAL) (leave blank to not search by this criterion): ");
	    String location = s.nextLine().toUpperCase();
	    
	    System.out.print("Control (PRIVATE, STATE, CITY)  (leave blank to not search by this criterion):");
	    String control = s.nextLine().toUpperCase();
	    
	    System.out.print("Number of Students (leave blank to not search by this criterion):");
	    String studentNum = s.nextLine();
	    
	    System.out.print("Percent of Female Students (leave blank to not search by this criterion):");
	    String femalePercent = s.nextLine();
	    
	    System.out.print("SAT Verbal (leave blank to not search by this criterion): ");
	    String satVerbal = s.nextLine();
	    
	    System.out.print("SAT Math (leave blank to not search by this criterion): ");
	    String satMath = s.nextLine();
	    
	    System.out.print("Expenses (leave blank to not search by this criterion): ");
	    String expenses = s.nextLine();
	    
	    System.out.print("% Financial Aid (leave blank to not search by this criterion): ");
	    String financialAid = s.nextLine();
	    
	    System.out.print("# Applicants (leave blank to not search by this criterion): ");
	    String applicants = s.nextLine();
	    
	    System.out.print("% Admitted (leave blank to not search by this criterion): ");
	    String admitted = s.nextLine();
	    
	    System.out.print("% Enrolled (leave blank to not search by this criterion): ");
	    String enrolled = s.nextLine();
	    
	    System.out.print("Academics Scale (1-5) (leave blank to not search by this criterion): ");
	    String academicsScale = s.nextLine();
	    
	    System.out.print("Social Scale (1-5) (leave blank to not search by this criterion): ");
	    String socialScale = s.nextLine();
	    
	    System.out.print("Quality of Life Scale (1-5) (leave blank to not search by this criterion): ");
	    String qualityOfLifeScale = s.nextLine();

	    return this.theSearchController.search(
	        state, location, control, studentNum, femalePercent,
	        satVerbal, satMath, expenses, financialAid, 
	        applicants, admitted, enrolled,
	        academicsScale, socialScale, qualityOfLifeScale
	    );

	
	}
	
	// ask for a school name to save, and attempt to save that school
	// to the list for the currently-logged-in user
	public boolean saveSchool(Scanner s) {
		System.out.print("School Name: ");
		String schoolName = s.nextLine();

		if (this.loggedInUser == null)
			return false;
		else
			return this.theSearchController.saveSchool(this.loggedInUser.getUsername(), schoolName);
	}
	
	//get a full University object by name
	public University getUniversityDetails(String schoolName) {
		return this.theSearchController.getUniversityDetails(schoolName);
	}
	
	// get the list of saved school names for the currently-logged-in user
	public List<University> getSavedSchoolsWithInfo() {
		return (this.theSearchController).getSavedSchoolsWithInfo(this.loggedInUser.getUsername());
	}

	/**
	 * Get the current username for the current user logged in via
	 * this UserInteraction class.
	 * 
	 * @return the username for the logged in user
	 */
	public Account getLoggedInUser() {
		return this.loggedInUser;
	}
	
	/**
     * allow an admin to edit a university's details
     * 
     * @param s Scanner for user input
     * @return true if university was successfully edited, false otherwise
     */
    public boolean editUniversity(Scanner s) {
        if (this.loggedInUser == null || !this.loggedInUser.isAdmin()) {
            System.out.println("Error: Only administrators can edit universities.");
            return false;
        }
        
        System.out.print("Enter university name: ");
        String schoolName = s.nextLine();
        
        return editUniversityByName(s, schoolName);
    }
    public boolean removeUniversity(String schoolName) {
        if (this.loggedInUser == null || !this.loggedInUser.isAdmin()) {
            System.out.println("Error: Only administrators can remove universities.");
            return false;
        }
        
        boolean result = this.theUniversityController.removeUniversity(schoolName);
        if (result) {
            System.out.println("University " + schoolName + " has been successfully removed.");
        } else {
            System.out.println("Failed to remove university " + schoolName + ". Please try again.");
        }
        return result;
    }
    
    /**
     * edit a university with the specified name
     * 
     * @param s Scanner for user input
     * @param schoolName Name of the university to edit
     * @return true if university was successfully edited, false otherwise
     */
    public boolean editUniversityByName(Scanner s, String schoolName) {
        if (this.loggedInUser == null || !this.loggedInUser.isAdmin()) {
            System.out.println("Error: Only administrators can edit universities.");
            return false;
        }
        
        // get current university details to use as defaults
        University currentDetails = this.theUniversityController.getUniversityByName(schoolName);
        if (currentDetails == null) {
            System.out.println("University not found: " + schoolName);
            return false;
        }
        
        System.out.println("\nEditing university: " + schoolName);
        System.out.println("(Press Enter to keep current values)\n");
        
        // get updated values, with current values as defaults
        String state = promptForStringWithDefault(s, "State", currentDetails.getState());
        String location = promptForStringWithDefault(s, "Location (URBAN, SUBURBAN, RURAL)", currentDetails.getLocation());
        String control = promptForStringWithDefault(s, "Control (PRIVATE, STATE, CITY)", currentDetails.getControl());
        
        int numStudents = promptForIntWithDefault(s, "Number of Students", currentDetails.getNumberOfStudents());
        double pctFemale = promptForDoubleWithDefault(s, "Percent Female", currentDetails.getPercentFemales());
        double satVerbal = promptForDoubleWithDefault(s, "SAT Verbal", currentDetails.getSATVerbal());
        double satMath = promptForDoubleWithDefault(s, "SAT Math", currentDetails.getSATMath());
        
        double expenses = promptForDoubleWithDefault(s, "Expenses", currentDetails.getExpenses());
        double pctFinancialAid = promptForDoubleWithDefault(s, "Percent Financial Aid", currentDetails.getPercentFinancialAid());
        int numApplicants = promptForIntWithDefault(s, "Number of Applicants", currentDetails.getNumberOfApplicants());
        double pctAdmitted = promptForDoubleWithDefault(s, "Percent Admitted", currentDetails.getPercentAdmitted());
        
        double pctEnrolled = promptForDoubleWithDefault(s, "Percent Enrolled", currentDetails.getPercentEnrolled());
        int academicsScale = promptForIntWithDefault(s, "Academics Scale (1-5)", currentDetails.getAcademicsScale());
        int socialScale = promptForIntWithDefault(s, "Social Scale (1-5)", currentDetails.getSocialScale());
        int qualityOfLifeScale = promptForIntWithDefault(s, "Quality of Life Scale (1-5)", currentDetails.getQualityOfLifeScale());
        
        // Create a new University object with the updated values
        University updatedUniversity = new University(
            schoolName, state, location, control,
            numStudents, pctFemale, satVerbal, satMath,
            expenses, pctFinancialAid, numApplicants, pctAdmitted,
            pctEnrolled, academicsScale, socialScale, qualityOfLifeScale
        );
        
        boolean result = this.theUniversityController.editUniversity(updatedUniversity);
        
        if (result) {
            System.out.println("\nUniversity updated successfully!");
        } else {
            System.out.println("\nFailed to update university. Please try again.");
        }
        
        return result;
    }
    
    /**
     * get all universities in the system
     * 
     * @return List of string arrays containing university details
     */
    public List<University> getAllUniversities() {
        return this.theUniversityController.getAllUniversities();
    }
    
    // helper methods for prompting with defaults
    
    /**
     * prompt for a string value with a default
     * 
     * @param s Scanner for input
     * @param prompt Text to display
     * @param defaultValue Default value to use if input is empty
     * @return User input or default value if input is empty
     */
    private String promptForStringWithDefault(Scanner s, String prompt, String defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String input = s.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }
    
    /**
     * prompt for an integer value with a default
     * 
     * @param s Scanner for input
     * @param prompt Text to display
     * @param defaultValue Default value to use if input is empty or invalid
     * @return User input as int or default value if input is empty or invalid
     */
    private int promptForIntWithDefault(Scanner s, String prompt, int defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String input = s.nextLine().trim();
        if (input.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Using default value.");
            return defaultValue;
        }
    }
    
    /**
     * prompt for a double value with a default
     * 
     * @param s Scanner for input
     * @param prompt Text to display
     * @param defaultValue Default value to use if input is empty or invalid
     * @return User input as double or default value if input is empty or invalid
     */
    private double promptForDoubleWithDefault(Scanner s, String prompt, double defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String input = s.nextLine().trim();
        if (input.isEmpty()) {
            return defaultValue;
        }
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Using default value.");
            return defaultValue;
        }
    }
    
    /**
     * Get the emphasis areas for a specific university
     * 
     * @param schoolName Name of the university
     * @return List of emphasis area names
     */
    public List<String> getUniversityEmphases(String schoolName) {
        return this.theSearchController.getUniversityEmphases(schoolName);
    }
    
    /**
     * Check if a school is already in the current user's saved schools list
     * 
     * @param schoolName School to check
     * @return true if school is already saved, false otherwise
     */
    public boolean isSchoolSaved(String schoolName) {
        if (this.loggedInUser == null) {
            return false;
        }
        
        return this.theSearchController.isSchoolSaved(this.loggedInUser.getUsername(), schoolName);
    }
    
    /**
     * save a school to the current user's saved schools list
     * 
     * @param schoolName Name of the school to save
     * @return true if successful, false otherwise
     */
    public boolean saveSchool(String schoolName) {
        if (this.loggedInUser == null) {
            return false;
        }
        
        return this.theSearchController.saveSchool(this.loggedInUser.getUsername(), schoolName);
    }
    

    public boolean editFirstName (String firstName,String newFirstName){
    	if (firstName.equals(newFirstName)) {
    		return false;
    	}else {
    		return theAccountController.editProfile((User)loggedInUser, newFirstName, loggedInUser.getLastName(), loggedInUser.getPassword());
    	}
    }
    
    public boolean editLastName(String lastName,String newLastName) throws CMCException {
    	if(lastName.equals(newLastName)) {
    		System.out.println("Erorr checking if old last name is the same as the new one");
    		return false;
    		}else {
    			System.out.println("Last name change succesful");
    			return theAccountController.editProfile(loggedInUser,newLastName,lastName,loggedInUser.getPassword());
    		}
    	}
    

    
    public boolean deactivateUser(Scanner s) throws CMCException {
        if (this.loggedInUser == null || !this.loggedInUser.isAdmin()) {
            System.out.println("Error: Only administrators can deactivate users.");
            return false;
        }
        
        System.out.print("Enter username to deactivate: ");
        String username = s.nextLine().trim();
        
        if (username.isEmpty()) {
            System.out.println("Error: Username cannot be empty.");
            return false;
        }
        
        try {
            boolean result = this.theAccountController.deactivateUser(username);
            if (result) {
                System.out.println("User " + username + " has been successfully deactivated.");
            }
            return result;
        } catch (CMCException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }
    public boolean activateUser(Scanner s) throws CMCException {
    	if (this.loggedInUser == null || !this.loggedInUser.isAdmin()) {
            System.out.println("Error: Only administrators can activate users.");
            return false;
        }
        
        System.out.print("Enter username to activate: ");
        String username = s.nextLine().trim();
        
        if (username.isEmpty()) {
            System.out.println("Error: Username cannot be empty.");
            return false;
        }
        
        try {
            boolean result = this.theAccountController.activateUser(username);
            if (result) {
                System.out.println("User " + username + " has been successfully activated.");
            }
            return result;
        } catch (CMCException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
		
    	
    }
    public void viewProfile() {
    	System.out.println("Your Username is "+ getLoggedInUser().getUsername());
    	System.out.println("Your Password is "+ getLoggedInUser().getPassword());
    	System.out.println("Your First Name is  is "+ getLoggedInUser().getFirstName());
    	System.out.println("Your Last Name is "+ getLoggedInUser().getLastName());
    }

    /**
     * Remove a school from the current user's saved schools list
     * 
     * @param schoolName Name of the school to remove
     * @return true if successful, false otherwise
     */
    public boolean removeSavedSchool(String schoolName) {
        if (this.loggedInUser == null) {
            return false;
        }
        
        return this.theSearchController.removeSavedSchool(this.loggedInUser.getUsername(), schoolName);
    }

    /**
     * get the 5 schools most similar to an entered University
     * 
     * @param original as University as the original University the User enters to compare to
     */
    public void getSimilarSchools(University original) {
    	List<University> similarSchools = theUniversityController.getSimilarSchools(original);
    	System.out.println("Here are the 5 schools most similar to " + original.getSchool());
    	for(University school : similarSchools) {
    		System.out.println(school.getSchool());
    	}
    }
}
