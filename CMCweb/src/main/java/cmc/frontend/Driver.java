package cmc.frontend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import cmc.CMCException;
import entities.Account;
import entities.University;

@SuppressWarnings("unused")
public class Driver {
	
	// the static UserInteraction object to use for all calls into CMC code
	private static UserInteraction ui = new UserInteraction();
	
	// other classes should *not* instantiate this class.  It is "pure static".
	private Driver() throws CMCException {
		throw new CMCException("Attempt to instantiate a Driver");
	}
	
	/**
	 * Get the selected menu option based on user entry.
	 * This reads one line from the provided Scanner.
	 * 
	 * @param s the Scanner from which to read the user's input
	 * @param minChoice the minimum allowed option (inclusive)
	 * @param maxChoice the maximum allowed option (inclusive)
	 * @return the selected integer, or -1 if invalid input is entered
	 */
	private static int getSingleMenuEntry(Scanner s, int minChoice, int maxChoice) {
		String choice = s.nextLine();
		try {
			int numChoice = Integer.parseInt(choice);
			if (numChoice < minChoice || numChoice > maxChoice)
				throw new NumberFormatException("Invalid selection");
			return numChoice;
		}
		catch (Exception e) {
			// here if either a non-integer is entered or it is outside
			// the legal range of values (per min/maxChoice)
			return -1;
		}
	}
	
	/**
	 * Get the selected menu option based on user entry.
	 * This reads lines from the provided Scanner until the user enters
	 * a menu option (number) that matches one of the options provided
	 * (i.e., is between 1 and the number of options).
	 * 
	 * @param s the Scanner from which to read the user's input
	 * @param options the menu options the user has
	 * @return the selected menu option, as an integer (1 more than the
	 * position in the options array)
	 */
	private static int getMenuOption(Scanner s, List<String> options) {		
		int choice = -1;
		while (choice == -1) {
			System.out.println("Choose an option:");
			for (int i = 0; i < options.size(); i++) {
				System.out.println((i+1) + ": " + options.get(i));
			}
			choice = getSingleMenuEntry(s, 1, options.size());
			if (choice == -1)
				System.out.println("Invalid option.");
		}
		
		return choice;
	}

	
	// print the header for the current menu
	private static void printHeader(String title) {
		String dashes = "";
		for (int i = 0; i < title.length(); i++)
			dashes += "-";

		System.out.println(dashes);
		System.out.println(title);
		System.out.println(dashes);
	}
	
	private static void adminUserListMenu(Scanner s) throws CMCException {
		printHeader("Admin User List");
		List<Account> allUsers = ui.getAllUsers();
		int idx = 1; //prints the location of the user in the database
		for (Account user : allUsers) {
			System.out.println("#" + idx + ": " + user.getUsername() + " | " + user.getFirstName() + " | " + user.getPassword());
			idx++;
		}
		System.out.println();
		
		int choice = getMenuOption(s, Arrays.asList("Add User", "Remove User", "Deactivate User", "Activate User", "Go Back"));
		
		switch(choice) {
		case 1:
			if (!ui.addUser(s))
				System.out.println("Failed to add new user.  (Username already exists?)");
			break;
		case 2:
			if (!ui.removeUser(s))
				System.out.println("Failed to remove user.  (Invalid username?)");
			break;
		case 3:
			if (!ui.deactivateUser(s))
				System.out.println("Failed to remove user.  (Invalid username?)");
			break;
		case 4:
			if (!ui.activateUser(s))
				System.out.println("Failed to activate user (Invalid username?)");
			return;
		case 5:
			return;
		default:
			System.err.println("Internal error: Unsupported option.");
			System.exit(1);
		}
	}
	
	/**
     * display the university management menu for administrators
     * 
     * @param s Scanner for user input
     */
    private static void adminUniversityMenu(Scanner s) {
        printHeader("University Management");
        
        int choice = getMenuOption(s, Arrays.asList("Browse Universities", "Search Universities", "Go Back"));
        
        switch(choice) {
        case 1:
            adminBrowseUniversitiesMenu(s);
            break;
        case 2:
            adminSearchUniversitiesMenu(s);
            break;
        case 3:
            return;
        default:
            System.err.println("Internal error: Unsupported option.");
            System.exit(1);
        }
    }
    
    /**
     * display a list of all universities for browsing and selection
     * 
     * @param s Scanner for user input
     */
    private static void adminBrowseUniversitiesMenu(Scanner s) {
        printHeader("Browse Universities");
        
        List<University> universities = ui.getAllUniversities();
        
        // Print column headers
        System.out.println("No. | School Name                 | State");
        System.out.println("----|----------------------------|--------");
        
        // this is for printing each university with proper formatting and numbering
        int idx = 1;
        for (University university : universities) {
            // Pad or truncate school name to 25 characters
            String schoolName = (university.getSchool() + "                         ").substring(0, 25);
            String state = university.getState();
            System.out.printf("%3d | %s | %s%n", idx++, schoolName, state);
        }
        System.out.println();
        
        System.out.println("Enter university number to edit (or 0 to go back): ");
        int universityNum = getSingleMenuEntry(s, 0, universities.size());
        
        if (universityNum > 0) {
            String universityName = universities.get(universityNum - 1).getSchool();
            schoolDetailsMenu(s, universityName, false);


            
            System.out.println("\nDo you want to edit this university? (Y/N): ");
            String choice = s.nextLine().trim().toUpperCase();
            
            if (choice.equals("Y")) {
                if (!ui.editUniversityByName(s, universityName)) {
                    System.out.println("Failed to edit university.");
                }
            }
        }
    }
    
    /**
     * allow administrators to search for universities to edit
     * 
     * @param s Scanner for user input
     */
    private static void adminSearchUniversitiesMenu(Scanner s) {
        printHeader("Search Universities");
        
        List<University> searchResult = ui.search(s);
        adminSearchResultsMenu(s, searchResult);
    }
    
    /**
     * display search results and allow administrators to edit universities
     * 
     * @param s Scanner for user input
     * @param results List of universities matching the search criteria
     */
    private static void adminSearchResultsMenu(Scanner s, List<University> results) {
        printHeader("Search Results");

        // Print column headers
        System.out.println("No. | School Name                 | State");
        System.out.println("----|----------------------------|--------");
 
        // print each school with proper formatting and numbering
        int idx = 1;
        for (University school : results) {
            // Pad or truncate school name to 25 characters
            String schoolName = (school.getSchool() + "                         ").substring(0, 25);
            String state = school.getState();
            System.out.printf("%3d | %s | %s%n", idx++, schoolName, state);
        }
        System.out.println();

        int choice = getMenuOption(s, Arrays.asList("Edit University", "View University Details", "Go Back"));

        switch(choice) {
        case 1:
            System.out.println("Enter the number of the university to edit: ");
            int universityNum = getSingleMenuEntry(s, 1, results.size());
            if (universityNum != -1) {
                String universityName = results.get(universityNum - 1).getSchool();
                if (!ui.editUniversityByName(s, universityName)) {
                    System.out.println("Failed to edit university.");
                }
            } else {
                System.out.println("Invalid university number.");
            }
            break;
        case 2:
            System.out.println("Enter the number of the university to view: ");
            int schoolNum = getSingleMenuEntry(s, 1, results.size());
            if (schoolNum != -1) {
            	schoolDetailsMenu(s, results.get(schoolNum - 1).getSchool(), false);
            } else {
                System.out.println("Invalid university number.");
            }
            break;
        case 3:
            return;
        default:
            System.err.println("Internal error: Unsupported option.");
            System.exit(1);
        }
    }
	
    // updated to add university management option
	private static void adminMenu(Scanner s) throws CMCException {
        printHeader("Admin Menu");
        
        int choice = getMenuOption(s, Arrays.asList("View List of Users", "University Management", "Logout"));
        
        switch(choice) {
        case 1:
            adminUserListMenu(s);
            break;
        case 2:
            adminUniversityMenu(s);
            break;
        case 3:
            ui.logout();
            break;
        default:
            System.err.println("Internal error: Unsupported option.");
            System.exit(1);
        }
    }
	
	// updated the searchResultsMenu method to call schoolDetailsMenu for School Details Page Enhancement
    private static void searchResultsMenu(Scanner s, List<University> results) {
        printHeader("Search Results");

        // print column headers
        System.out.println("No. | School Name                 | State");
        System.out.println("----|----------------------------|--------");
 
        // print each school with proper formatting and numbering
        int idx = 1;
        for (University school : results) {

            String schoolName = (school.getSchool() + "                         ").substring(0, 25);
            String state = school.getState();
            System.out.printf("%3d | %s | %s%n", idx++, schoolName, state);
        }
        System.out.println();

        int choice = getMenuOption(s, Arrays.asList("View School Details", "Save School", "Go Back"));

        switch(choice) {
        case 1:
            // view school details
            System.out.println("Enter the number of the school to view: ");
            int schoolNum = getSingleMenuEntry(s, 1, results.size());
            if (schoolNum != -1) {
                schoolDetailsMenu(s, results.get(schoolNum - 1).getSchool(), false);
            } else {
                System.out.println("Invalid school number.");
            }
            break;
        case 2:
            // save school 
            if (!ui.saveSchool(s)) {
                System.out.println("Failed to save school. (Already in saved list?)");
            }
            break;
        case 3:
            return;
        default:
            System.err.println("Internal error: Unsupported option.");
            System.exit(1);
        }
    }

	
	/**
     * display the details of a school and show relevant action options
     * 
     * @param s Scanner for user input
     * @param schoolName Name of the school to display
     * @param fromSavedList Whether this is being accessed from saved schools list
     */
    private static void schoolDetailsMenu(Scanner s, String schoolName, boolean fromSavedList) {
        University details = ui.getUniversityDetails(schoolName);
        if (details == null) {
            System.out.println("Error: Could not find school details.");
            return;
        }
        
        // get emphasis areas
        List<String> emphases = ui.getUniversityEmphases(schoolName);
        
        // display school details
        printHeader("School Details: " + details.getSchool()); //[0]
        
        System.out.println("General Information:");
        System.out.println("----------------------------------------");
        System.out.println("State: " + details.getState()); //[1]
        System.out.println("Location: " + details.getLocation()); //[2]
        System.out.println("Control: " + details.getControl()); //[3]
        
        System.out.println("\nStudent Body:");
        System.out.println("----------------------------------------");
        System.out.println("Number of Students: " + details.getNumberOfStudents()); //[4]
        System.out.println("Percent Female: " + details.getPercentFemales() + "%"); //[5]
        
        System.out.println("\nAcademics:");
        System.out.println("----------------------------------------");
        System.out.println("SAT Verbal: " + details.getSATVerbal()); //[6]
        System.out.println("SAT Math: " + details.getSATMath()); //[8]
        System.out.println("Academic Scale (1-5): " + details.getAcademicsScale()); //[13]
        System.out.println("Social Scale (1-5): " + details.getSocialScale()); //[14]
        System.out.println("Quality of Life Scale (1-5): " + details.getQualityOfLifeScale()); //[15]
        
        // sisplay emphasis areas if any even exist
        if (!emphases.isEmpty()) {
            System.out.println("\nEmphasis Areas:");
            System.out.println("----------------------------------------");
            for (String emphasis : emphases) {
                System.out.println("- " + emphasis);
            }
        }
        
        System.out.println("\nFinancial Information:");
        System.out.println("----------------------------------------");
        System.out.println("Expenses: $" + details.getExpenses()); //[8]
        System.out.println("Percent Financial Aid: " + details.getPercentFinancialAid() + "%"); //[9]
        
        System.out.println("\nAdmissions:");
        System.out.println("----------------------------------------");
        System.out.println("Number of Applicants: " + details.getNumberOfApplicants()); //[10]
        System.out.println("Percent Admitted: " + details.getPercentAdmitted() + "%"); //[11]
        System.out.println("Percent Enrolled: " + details.getPercentEnrolled() + "%"); //[12]
        
        System.out.println();
        
        // different options based on where we came from
        List<String> options = new ArrayList<>();
        boolean isAlreadySaved = ui.isSchoolSaved(schoolName);
        
        if (!fromSavedList && !isAlreadySaved) {
            options.add("Save School to My List");
        }
        options.add("View Similar Schools");
        options.add("Go Back");
        
        int choice = getMenuOption(s, options);
        
        if (choice == 1 && !fromSavedList && !isAlreadySaved) {
            if (ui.saveSchool(schoolName)) {
                System.out.println("School saved successfully!");
            } else {
                System.out.println("Failed to save school. Please try again.");
            }
        }
        if (choice == 2) {
        	ui.getSimilarSchools(details);
        }
        // if the choice is "go back" or after saving, we just return to the previous menu
    }
	
	
	
	// updated the userSavedSchoolListMenu to allow viewing details for School Details Page Enhancement
    private static void userSavedSchoolListMenu(Scanner s) {
        printHeader("User Saved School List");
        
        List<University> schools = ui.getSavedSchoolsWithInfo();
        
        // print column headers
        System.out.println("No. | School Name               | State |   Time   ");
        System.out.println("----|---------------------------|-------|----------");

        // print each school with proper formatting and numbering
        int idx = 1;
        
        //formatter to convert between LocalDate and String; courtesy of chatGPT
 		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US);
 		
        for (University school : schools) {
            String schoolName = (school.getSchool() + "                         ").substring(0, 25);
            String state = school.getState();
            String time = school.getTimestamp().format(formatter);
            System.out.printf("%3d | %s | %s | %s%n", idx++, schoolName, state, time);
        }
        System.out.println();
        
        int choice = getMenuOption(s, Arrays.asList("View School Details", "Remove School", "Go Back"));
        
        switch(choice) {
        case 1:
            // view the school details
            System.out.println("Enter the number of the school to view: ");
            int schoolNum = getSingleMenuEntry(s, 1, schools.size());
            if (schoolNum != -1) {
                schoolDetailsMenu(s, schools.get(schoolNum - 1).getSchool(), true);
            } else {
                System.out.println("Invalid school number.");
            }
            break;
        case 2:
            // remove a school
            System.out.println("Enter the number of the school to remove: ");
            int removeNum = getSingleMenuEntry(s, 1, schools.size());
            if (removeNum != -1) {
                String schoolName = schools.get(removeNum - 1).getSchool();
                if (ui.removeSavedSchool(schoolName)) {
                    System.out.println("School removed successfully!");
                } else {
                    System.out.println("Failed to remove school. Please try again.");
                }
            } else {
                System.out.println("Invalid school number.");
            }
            break;
        case 3:
            return;
        default:
            System.err.println("Internal error: Unsupported option.");
            System.exit(1);
        }
    }
    
   
    private static void editProfile(Scanner s) {
    	printHeader("Edit Profile");
    	
    	int choice = getMenuOption(s, Arrays.asList("Edit First Name","Edit Last Name","Edit Password","Go back"));
    	switch(choice) {
    	case 1:
    		String firstName = null;
			ui.editProfile(firstName);
			@SuppressWarnings("unused") String newFirstName = "";
			System.out.println("Enter new first name: ");
			newFirstName =s.nextLine();
	
    		break;
    		
    	case 2:
    		String lastName = null;
    		ui.editProfile(lastName);
    		@SuppressWarnings("unused") String newLastName = "";
    		System.out.println("Enter new last name: ");
    		newLastName = s.nextLine();
    		break;
    		
    	case 3: 
    		String password = null;
    		ui.editProfile(password);
    		@SuppressWarnings("unused") String newPassword ="";
    		System.out.println("Enter new password");
    		newPassword = s.nextLine();
    		break;
    	
    	case 4:
    		return;
    		
    	}
    	
    	
    }
	
	private static void regularUserMenu(Scanner s) {
		printHeader("User Menu");
		
		int choice = getMenuOption(s, Arrays.asList("Search", "View Saved Schools","Edit profile","View Profile", "Logout"));
		
		switch(choice) {
		case 1:
			List<University> searchResult = ui.search(s);
			searchResultsMenu(s, searchResult);
			break;
		case 2:
			userSavedSchoolListMenu(s);
			break;
		case 3:
			editProfile(s);
			break;
		case 4:
			ui.viewProfile();
			break;
		case 5:
			ui.logout();
			break;
		default:
			System.err.println("Internal error: Unsupported option.");
			System.exit(1);
		}
	}

	private static void topMenu(Scanner s) {
		printHeader("Welcome to Choose My College (CMC)!");
		System.out.println("Please log in.");

		String username = "";
		while (username.trim().isEmpty()) {
			System.out.print("Username: ");
			username = s.nextLine();
		}

		System.out.print("Password: ");
		String password = s.nextLine();

		boolean success = ui.login(username, password);
		if (success)
			System.out.println("Redirecting to main menu.");
	}

	// main just forever prints the relevant menu
	public static void main(String[] args) throws CMCException {
		Scanner s = new Scanner(System.in);
		
		while (true) {
			if (ui.getLoggedInUser() == null)
				topMenu(s);
			else if (ui.getLoggedInUser().isAdmin())
				adminMenu(s);
			else
				regularUserMenu(s);
		}
	}

}
