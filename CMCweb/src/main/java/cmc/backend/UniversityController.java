package cmc.backend;

import java.util.ArrayList;
import java.util.List;
import cmc.CMCException;
import entities.University;

public class UniversityController {
	private DatabaseController myDBController;
	
	// Construct a SystemController using the basic (no parameter)
	// DatabaseController as the underlying database access.
	public UniversityController() {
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
	
	public boolean addUniversity(University university) {
	
		try {
			return this.myDBController.addUniversity(university);
		} catch (CMCException e) {
	
		return false;
	}
}
	
	
    public boolean editUniversity(University university) {
        
    	try {
			return this.myDBController.editUniversity(university);
		} catch (CMCException e) {
		
			return false;
		}
    }
    /**
     * Remove a university from the system
     * 
     * @param schoolName Name of the university to remove
     * @return true if university was successfully removed, false otherwise
     */
    public boolean removeUniversity(String schoolName) {
        try {
            return this.myDBController.removeUniversity(schoolName);
        } catch (CMCException e) {
            return false;
        }
    }
    
    /**
     * get university details by name
     * 
     * @param schoolName Name of the university to retrieve
     * @return String array containing university details or null if not found
     */
    public University getUniversityByName(String schoolName) {
        return this.myDBController.getUniversityByName(schoolName);
    }
    
    /**
     * get all universities in the system
     * 
     * @return List of string arrays containing university details
     */
    public List<University> getAllUniversities() {
        return this.myDBController.getAllUniversities();
    }
	
    /**
     * input a University and get the 5 schools most similar to that University
     * 
     * @param original as University as the entered University to compare to
     * @return List<University> as the list of 5 similar schools
     */
    public List<University> getSimilarSchools(University original){
    	//get original University's values
    	String o_state = original.getState(); //0-1
    	String o_location = original.getLocation(); //0-1
    	String o_control = original.getControl(); //0-1
    	
    	int o_numberOfStudents = original.getNumberOfStudents(); //10000-40000
    	double o_percentFemales = original.getPercentFemales(); //%
    	double o_SATVerbal = original.getSATVerbal(); //200-800
    	double o_SATMath = original.getSATMath(); //200-800
    	
    	double o_expenses = original.getExpenses(); //10438-62915
    	double o_percentFinancialAid = original.getPercentFinancialAid(); //% 
    	int o_numberOfApplicants = original.getNumberOfApplicants(); //4000-17000
    	double o_percentAdmitted = original.getPercentAdmitted(); //%
    	
    	double o_percentEnrolled = original.getPercentEnrolled(); //%
    	int o_academicsScale = original.getAcademicsScale(); //1-5
    	int o_socialScale = original.getSocialScale(); //1-5
    	int o_qualityOfLifeScale = original.getQualityOfLifeScale(); //1-5
    	
    	//make blank list for similar schools
    	List<University> similar = new ArrayList<University>();
    	double similarityScore = 0;
    	double savedSimilarityScore = 999;
    	University similarUniversity = null;
    	
    	//get all Universities except original
    	List<University> all = getAllUniversities();
    	all.remove(original); //currently doesn't work
    	
    	//loop 5 times to get 5 schools
    	for(int i=0; i<5; i++) {
    		
    		//loop through each school to find most similar one
    		for(University u : all) {
    			
    			//calculate the similarity between the original and this University
    			if(!u.getState().equals(o_state)) {similarityScore++;}
    			if(!u.getLocation().equals(o_location)) {similarityScore++;}
    			if(!u.getControl().equals(o_control)) {similarityScore++;}
    			
    			similarityScore += Math.abs((o_numberOfStudents-u.getNumberOfStudents())/30000);
    			similarityScore += Math.abs((o_percentFemales-u.getPercentFemales())/100);
    			similarityScore += Math.abs((o_SATVerbal-u.getSATVerbal())/600);
    			similarityScore += Math.abs((o_SATMath-u.getSATMath())/600);

    			similarityScore += Math.abs((o_expenses-u.getExpenses())/52600);
    			similarityScore += Math.abs((o_percentFinancialAid-u.getPercentFinancialAid())/100);
    			similarityScore += Math.abs((o_numberOfApplicants-u.getNumberOfApplicants())/13000);
    			similarityScore += Math.abs((o_percentAdmitted-u.getPercentAdmitted())/100);

    			similarityScore += Math.abs((o_percentEnrolled-u.getPercentEnrolled())/100);
    			similarityScore += Math.abs((o_academicsScale-u.getAcademicsScale())/4);
    			similarityScore += Math.abs((o_socialScale-u.getSocialScale())/4);
    			similarityScore += Math.abs((o_qualityOfLifeScale-u.getQualityOfLifeScale())/4);
    			
    			//if this is the most similar University so far, save the score and University
    			if(similarityScore < savedSimilarityScore) {
    				savedSimilarityScore = similarityScore;
    				similarUniversity = u;
    			}
    			
    			//reset the similarityScore for the next University
    			similarityScore = 0;
    		}
    		
    		//add the most similar University, and remove it from the other Universities so it isn't double-counted
    		similar.add(similarUniversity);
    		all.remove(similarUniversity);
    		
    		//reset scores for the next pass through the University list
    		savedSimilarityScore = 999;
    		similarityScore = 0;
    	}
    	return similar;
    }
}

