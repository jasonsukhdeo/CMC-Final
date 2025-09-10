/**
 * 
 */
package cmc.backend;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import cmc.CMCException;
import entities.University;


public class UniversityControllerTest {
    private UniversityController universityController;
    private DatabaseController mockDBController;
    
    // Test university data
    private static final String TEST_UNIVERSITY = "TEST_UNIVERSITY";
    private static final String TEST_STATE = "MINNESOTA";
    private static final String TEST_LOCATION = "URBAN";
    private static final String TEST_CONTROL = "PRIVATE";
    private static final int TEST_NUM_STUDENTS = 5000;
    private static final double TEST_PCT_FEMALE = 60.0;
    private static final double TEST_SAT_VERBAL = 550.0;
    private static final double TEST_SAT_MATH = 570.0;
    private static final double TEST_EXPENSES = 30000.0;
    private static final double TEST_PCT_FINANCIAL_AID = 70.0;
    private static final int TEST_NUM_APPLICANTS = 8000;
    private static final double TEST_PCT_ADMITTED = 65.0;
    private static final double TEST_PCT_ENROLLED = 35.0;
    private static final int TEST_ACADEMICS_SCALE = 3;
    private static final int TEST_SOCIAL_SCALE = 4;
    private static final int TEST_QUALITY_SCALE = 3;
    
    private University testUniversity;
    
    @Before
    public void setUp() throws Exception {
        universityController = new UniversityController();
        mockDBController = new DatabaseController();
        universityController.injectMock(mockDBController);
        
        // Create test university
        testUniversity = new University(TEST_UNIVERSITY, TEST_STATE, TEST_LOCATION, TEST_CONTROL,
                TEST_NUM_STUDENTS, TEST_PCT_FEMALE, TEST_SAT_VERBAL, TEST_SAT_MATH,
                TEST_EXPENSES, TEST_PCT_FINANCIAL_AID, TEST_NUM_APPLICANTS, TEST_PCT_ADMITTED,
                TEST_PCT_ENROLLED, TEST_ACADEMICS_SCALE, TEST_SOCIAL_SCALE, TEST_QUALITY_SCALE);
    }
    
    @After
    public void tearDown() throws Exception {
        // Clean up test university if it was added
        try {
            mockDBController.removeUniversity(TEST_UNIVERSITY);
        } catch (CMCException e) {
            // Ignore if university doesn't exist
        }
    }
    
    @Test
    public void testAddUniversity() {
        boolean result = universityController.addUniversity(testUniversity);
        assertTrue(result);
        
        // Verify university was added
        University addedUniversity = universityController.getUniversityByName(TEST_UNIVERSITY);
        assertNotNull(addedUniversity);
        assertEquals(TEST_UNIVERSITY, addedUniversity.getSchool());
        assertEquals(TEST_STATE, addedUniversity.getState());
    }
    
    @Test
    public void testEditUniversity() {
        // First add the university
        universityController.addUniversity(testUniversity);
        
        // Create modified version
        University modifiedUniversity = new University(TEST_UNIVERSITY, "WISCONSIN", "SUBURBAN", TEST_CONTROL,
                TEST_NUM_STUDENTS + 1000, TEST_PCT_FEMALE + 5.0, TEST_SAT_VERBAL + 20.0, TEST_SAT_MATH + 20.0,
                TEST_EXPENSES + 5000.0, TEST_PCT_FINANCIAL_AID + 5.0, TEST_NUM_APPLICANTS + 1000, 
                TEST_PCT_ADMITTED + 5.0, TEST_PCT_ENROLLED + 5.0, TEST_ACADEMICS_SCALE + 1, 
                TEST_SOCIAL_SCALE + 1, TEST_QUALITY_SCALE + 1);
        
        boolean result = universityController.editUniversity(modifiedUniversity);
        assertTrue(result);
        
        // Verify changes
        University updatedUniversity = universityController.getUniversityByName(TEST_UNIVERSITY);
        assertNotNull(updatedUniversity);
        assertEquals("WISCONSIN", updatedUniversity.getState());
        assertEquals("SUBURBAN", updatedUniversity.getLocation());
        assertEquals(TEST_NUM_STUDENTS + 1000, updatedUniversity.getNumberOfStudents());
    }
    
    @Test
    public void testGetUniversityByName() {
        // First add the university
        universityController.addUniversity(testUniversity);
        
        // Test getting existing university
        University university = universityController.getUniversityByName(TEST_UNIVERSITY);
        assertNotNull(university);
        assertEquals(TEST_UNIVERSITY, university.getSchool());
        assertEquals(TEST_STATE, university.getState());
        assertEquals(TEST_LOCATION, university.getLocation());
        
        // Test getting non-existent university
        University nonExistent = universityController.getUniversityByName("NON_EXISTENT_UNIVERSITY");
        assertNull(nonExistent);
    }
    
    @Test
    public void testGetAllUniversities() {
        // First add the test university
        universityController.addUniversity(testUniversity);
        
        // Get all universities
        java.util.List<University> universities = universityController.getAllUniversities();
        assertNotNull(universities);
        assertTrue(universities.size() > 0);
        
        // Verify our test university is in the list
        boolean found = false;
        for (University u : universities) {
        	
            if (u.getSchool().equals(TEST_UNIVERSITY)) {
                found = true;
                assertEquals(TEST_STATE, u.getState());
                assertEquals(TEST_LOCATION, u.getLocation());
                break;
            }
        }
        assertTrue(found);
    }
} 
