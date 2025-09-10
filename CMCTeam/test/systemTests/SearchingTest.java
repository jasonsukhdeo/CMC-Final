package systemTests;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import cmc.backend.DatabaseController;
import cmc.backend.SearchController;
import entities.University;

public class SearchingTest {
	private SearchController searchController;
	private DatabaseController myDBController;
    
    @Before
    public void setUp() {
        searchController = new SearchController();
        myDBController = new DatabaseController();
    }
    
    @Test
    public void testSearchByStateAndLocation() {
        // search for universities in Minnesota that are URBAN
        List<University> results = searchController.search("MINNESOTA", "URBAN","","","");
        
        assertNotNull("Search results should not be null", results);
        assertFalse("Search results should not be empty", results.isEmpty());
        
        // verify each result matches both criteria
        for (University uni : results) {
            assertEquals("State should be MINNESOTA", "MINNESOTA", uni.getState());
            assertEquals("Location should be URBAN", "URBAN", uni.getLocation());
        }
    }
    
    @Test
    public void testSearchByLocationOnly() {
        // search for all of the RURAL universities
        List<University> results = searchController.search("", "RURAL","","","");
        
        assertNotNull("Search results should not be null", results);
        
        // verify result is RURAL!!
        for (University uni : results) {
            assertEquals("Location should be RURAL", "RURAL", uni.getLocation());
        }
    }
    
    @Test
    public void testSearchByStateOnly() {
        // search for all universities in CALIFORNIA
        List<University> results = searchController.search("CALIFORNIA", "","","","");
        
        assertNotNull("Search results should not be null", results);
        assertFalse("Search results should not be empty", results.isEmpty());
        
        // verify each result is in CALIFORNIA!
        for (University uni : results) {
            assertEquals("State should be CALIFORNIA", "CALIFORNIA", uni.getState());
        }
    }
    
    @Test
    public void testSearchWithNoMatchingResults() {
        // search with criteria that should match no universities
        List<University> results = searchController.search("NONEXISTENT", "URBAN","","","");
        
        assertNotNull("Search results should not be null", results);
        assertTrue("Search results should be empty", results.isEmpty());
    }
    
    @Test
    public void testSearchWithEmptyCriteria() {
        // search with no criteria (this should return all universities)
        List<University> results = searchController.search("", "","","","");
        
        assertNotNull("Search results should not be null", results);
        assertFalse("Search results should not be empty", results.isEmpty());
        
        // get all universities for comparison
        List<University> allUniversities = myDBController.getAllUniversities(); 
        assertEquals("Should return all universities", allUniversities.size(), results.size());
    }
    
    @Test
    public void testSearchWithInvalidLocation() {
        // test search with an invalid location value
        List<University> results = searchController.search("MINNESOTA", "INVALID_LOCATION","","","");
        
        assertNotNull("Search results should not be null", results);
        assertTrue("Search results should be empty for invalid location", results.isEmpty());
    }
    
    @Test
    public void testSearchStateLocationCombinations() {
        // test various combinations of state and location
        List<University> results1 = searchController.search("MINNESOTA", "SUBURBAN","","","");
        List<University> results2 = searchController.search("CALIFORNIA", "URBAN","","","");
        List<University> results3 = searchController.search("NEW YORK", "RURAL","","","");
        
        // each result set should contain universities matching both criteria
        for (University uni : results1) {
            assertEquals("State should be MINNESOTA", "MINNESOTA", uni.getState());
            assertEquals("Location should be SUBURBAN", "SUBURBAN", uni.getLocation());
        }
        
        for (University uni : results2) {
            assertEquals("State should be CALIFORNIA", "CALIFORNIA", uni.getState());
            assertEquals("Location should be URBAN", "URBAN", uni.getLocation());
        }
        
        for (University uni : results3) {
            assertEquals("State should be NEW YORK", "NEW YORK", uni.getState());
            assertEquals("Location should be RURAL", "RURAL", uni.getLocation());
        }
    }
}
