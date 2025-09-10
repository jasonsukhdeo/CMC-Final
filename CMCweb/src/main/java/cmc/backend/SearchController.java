package cmc.backend;

import java.util.ArrayList;
import java.util.List;

import cmc.CMCException;
import entities.University;

public class SearchController {
	DatabaseController myDBController;
	
	// Construct a SystemController using the basic (no parameter)
	// DatabaseController as the underlying database access.
	public SearchController() {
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
	
	// this REGULAR USER ONLY method searches for schools in the database
	// based on provided criteria (just state and location for now)
	public List<University> search(String state, String location, String control, String studentNum, String femalePercent,
			  String satVerbal, String satMath, String expenses, String financialAid, 
			  String applicants, String admitted, String enrolled,
			  String academicsScale, String socialScale, String qualityOfLifeScale) {
		List<University> schoolList = this.myDBController.getAllUniversities();
		List<University> filteredList = new ArrayList<University>();

			for (int i = 0; i < schoolList.size(); i++) {
				University school = schoolList.get(i);
				boolean stateMatch = state.isEmpty() || school.getState().equals(state);
		        boolean locationMatch = location.isEmpty() || school.getLocation().equals(location);
		        boolean controlMatch = control.isEmpty() || school.getControl().equals(control);
		        boolean studentNumMatch = studentNum.isEmpty() || school.getNumberOfStudents() == Integer.parseInt(studentNum);
		        boolean femalePercentMatch = femalePercent.isEmpty() || school.getPercentFemales() == Double.parseDouble(studentNum);
		        boolean satVerbalMatch = satVerbal.isEmpty() || school.getSATVerbal() == Double.parseDouble(satVerbal);
				boolean satMathMatch = satMath.isEmpty() || school.getSATMath() == Double.parseDouble(satMath);
				boolean expensesMatch = expenses.isEmpty() || school.getExpenses() == Double.parseDouble(expenses);
				boolean financialAidMatch = financialAid.isEmpty() || school.getPercentFinancialAid() == Double.parseDouble(financialAid);
				boolean applicantsMatch = applicants.isEmpty() || school.getNumberOfApplicants() == Integer.parseInt(applicants);
				boolean admittedMatch = admitted.isEmpty() || school.getPercentAdmitted() == Double.parseDouble(admitted);
				boolean enrolledMatch = enrolled.isEmpty() || school.getPercentEnrolled() == Double.parseDouble(enrolled);
				boolean academicsScaleMatch = academicsScale.isEmpty() || school.getAcademicsScale() == Integer.parseInt(academicsScale);
				boolean socialScaleMatch = socialScale.isEmpty() || school.getSocialScale() == Integer.parseInt(socialScale);
				boolean qualityOfLifeScaleMatch = qualityOfLifeScale.isEmpty() || school.getQualityOfLifeScale() == Integer.parseInt(qualityOfLifeScale);
				
				if (stateMatch && locationMatch && controlMatch && studentNumMatch && femalePercentMatch &&
					satVerbalMatch && satMathMatch && expensesMatch && financialAidMatch && 
					applicantsMatch && admittedMatch && enrolledMatch &&
					academicsScaleMatch && socialScaleMatch && qualityOfLifeScaleMatch) {
					filteredList.add(school);
				}
			}  
			return filteredList;
		}
	
	// overloaded search method
	public List<University> search(String state, String location, String control, String studentNum, String femalePercent) {
	    return search(state, location, control, studentNum, femalePercent, 
	                 "", "", "", "", "", "", "", "", "", "");
	}
	
	// this REGULAR USER ONLY method attempts to add the provided school
	// to the list of saved schools for the provided username
	public boolean saveSchool(String user, String school) {
		try {
			return this.myDBController.saveSchool(user, school);
		} catch (Error e) {

			return false;
		}
	}
	
	//get a list of University objects that have been saved to a user
	public List<University> getSavedSchoolsWithInfo(String user) {
 		return this.myDBController.getSavedSchoolsWithInfo(user);
 	}
	
	//get a full University object by name
	public University getUniversityDetails(String schoolName) {
		return this.myDBController.getUniversityByName(schoolName);
	}
	
	/**
     * Get the emphasis areas for a specific university
     * 
     * @param schoolName Name of the university
     * @return List of emphasis area names
     */
    public List<String> getUniversityEmphases(String schoolName) {
        return this.myDBController.getUniversityEmphases(schoolName);
    }
    
    /**
     * check if a school is already in a user's saved schools list
     * 
     * @param username User to check
     * @param schoolName School to check
     * @return true if school is already saved, false otherwise
     */
    public boolean isSchoolSaved(String username, String schoolName) {
        List<University> savedSchools = getSavedSchoolsWithInfo(username);
        
        for (University school : savedSchools) {
            if (school.getSchool().equals(schoolName)) {
                return true;
            }
        }
        
        return false;
    }
	
	/**
     * Remove a school from a user's saved schools list
     * 
     * @param username User whose list to modify
     * @param schoolName School to remove
     * @return true if successful, false otherwise
     */
    public boolean removeSavedSchool(String username, String schoolName) {
        try {
            return this.myDBController.removeSavedSchool(username, schoolName);
        } catch (CMCException e) {
            return false;
        }
    }
	
}

