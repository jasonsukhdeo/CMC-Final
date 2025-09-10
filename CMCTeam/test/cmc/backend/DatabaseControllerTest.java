package cmc.backend;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import cmc.CMCException;
import dblibrary.project.csci230.UniversityDBLibrary;
import entities.University;
import entities.User;
import junit.framework.Assert;

@SuppressWarnings("deprecation")
public class DatabaseControllerTest {

	private DatabaseController db;
	public UniversityDBLibrary database;
	
	private User testUser;
	//values for the testUser
	private String testUName = "testUName";
	private String testPass = "testPass";
	private String testFName = "testFName";
	private String testLName = "testLName";
	
	private University TEST_SCHOOL; 
    // values for the test university
	private String TEST_UNIVERSITY = "TEST_UNIVERSITY";
    private String TEST_STATE = "MINNESOTA";
    private String TEST_LOCATION = "URBAN";
    private String TEST_CONTROL = "PRIVATE";
    private int TEST_NUM_STUDENTS = 5000;
    private double TEST_PCT_FEMALE = 60.0;
    private double TEST_SAT_VERBAL = 550.0;
    private double TEST_SAT_MATH = 570.0;
    private double TEST_EXPENSES = 30000.0;
    private double TEST_PCT_FINANCIAL_AID = 70.0;
    private int TEST_NUM_APPLICANTS = 8000;
    private double TEST_PCT_ADMITTED = 65.0;
    private double TEST_PCT_ENROLLED = 35.0;
    private int TEST_ACADEMICS_SCALE = 3;
    private int TEST_SOCIAL_SCALE = 4;
    private int TEST_QUALITY_SCALE = 3;
    
	@Before
	public void setUp() throws Exception {
		db = new DatabaseController();
		this.database = new UniversityDBLibrary("hardcode", "Csci230$");
		testUser = new User(testUName, testPass, testFName, testLName, 'Y', null);
		db.addUser(testUser);
		TEST_SCHOOL = new University(TEST_UNIVERSITY, TEST_STATE, TEST_LOCATION, TEST_CONTROL,
				TEST_NUM_STUDENTS, TEST_PCT_FEMALE, TEST_SAT_VERBAL, TEST_SAT_MATH,
				TEST_EXPENSES, TEST_PCT_FINANCIAL_AID, TEST_NUM_APPLICANTS, TEST_PCT_ADMITTED,
				TEST_PCT_ENROLLED, TEST_ACADEMICS_SCALE, TEST_SOCIAL_SCALE, TEST_QUALITY_SCALE);
		db.addUniversity(TEST_SCHOOL);
	}

	@After
	public void tearDown() throws Exception {
		db.removeUser(testUName);
		this.database.university_deleteUniversity(TEST_UNIVERSITY);
	}

	@Test
	public void testEditUniversity() {
		University modifiedSchool = new University(TEST_UNIVERSITY, "WISCONSIN", "SUBURBAN", TEST_CONTROL,
				TEST_NUM_STUDENTS + 1000, TEST_PCT_FEMALE + 5.0, TEST_SAT_VERBAL + 20.0, TEST_SAT_MATH + 20.0,
				TEST_EXPENSES + 5000.0, TEST_PCT_FINANCIAL_AID + 5.0, TEST_NUM_APPLICANTS + 1000, 
				TEST_PCT_ADMITTED + 5.0, TEST_PCT_ENROLLED + 5.0, TEST_ACADEMICS_SCALE + 1, 
				TEST_SOCIAL_SCALE + 1, TEST_QUALITY_SCALE + 1);
		
		try {

			boolean result = db.editUniversity(modifiedSchool);
			assertTrue(result);
			
			University updatedSchool = db.getUniversityByName(TEST_UNIVERSITY);
			assertNotNull(updatedSchool);
			assertEquals("WISCONSIN", updatedSchool.getState());
			assertEquals("SUBURBAN", updatedSchool.getLocation());
			assertEquals(TEST_NUM_STUDENTS + 1000, updatedSchool.getNumberOfStudents());
		} catch (CMCException e) {
			fail("Exception occurred while editing university: " + e.getMessage());
		}
	}

	@Test
	public void testGetUser() {
		Assert.assertNotNull(db.getUser(testUName));
	}

	@Test
	public void testGetAllUsers() {
		Assert.assertTrue(db.getAllUsers().size() > 0);
	}

	@Test
	public void testGetUniversityEmphases() {
		List<String> emphases = db.getUniversityEmphases(TEST_UNIVERSITY);
		assertNotNull(emphases);
	
		assertEquals(0, emphases.size());
	}

	@Test
	public void testSaveSchool() {
		Assert.assertTrue(db.saveSchool(testUName, TEST_UNIVERSITY));
	}

	@Test
	public void testEditUser() {
	
		User modifiedUser = new User(testUName, "newPassword", "newFirstName", "newLastName", 'Y', null);
		
		try {
	
			boolean result = db.editUser(modifiedUser);
			assertTrue(result);

			User updatedUser = (User) db.getUser(testUName);
			assertNotNull(updatedUser);
			assertEquals("newFirstName", updatedUser.getFirstName());
			assertEquals("newLastName", updatedUser.getLastName());
			assertEquals("newPassword", updatedUser.getPassword());
		} catch (CMCException e) {
			fail("Exception occurred while editing user: " + e.getMessage());
		}
	}

	@Test
	public void testGetAllUniversities() {
		Assert.assertTrue(db.getAllUniversities().size() > 0);
	}

	@Test
	public void testGetUniversityByName() {
		University university = db.getUniversityByName(TEST_UNIVERSITY);
		assertNotNull(university);
		assertEquals(TEST_UNIVERSITY, university.getSchool());
		assertEquals(TEST_STATE, university.getState());
		assertEquals(TEST_LOCATION, university.getLocation());
		assertEquals(TEST_CONTROL, university.getControl());
		assertEquals(TEST_NUM_STUDENTS, university.getNumberOfStudents());
		
		// Test with non-existent university
		University nonExistent = db.getUniversityByName("NON_EXISTENT_UNIVERSITY");
		assertNull(nonExistent);
	}

	@Test
	public void testGetSavedSchoolsWithInfo() {
		db.saveSchool(testUName, TEST_UNIVERSITY);
		Assert.assertEquals(TEST_UNIVERSITY, db.getSavedSchoolsWithInfo(testUName).get(0).getSchool());
	}

	@Test
	public void testDeactivateUser() throws CMCException {
		Assert.assertEquals(true, db.deactivateUser(testUName));
		Assert.assertEquals('N', db.getUser(testUName).getActivated());
	}

	@Test
	public void testRemoveSavedSchool() {
		try {
			
			db.saveSchool(testUName, TEST_UNIVERSITY);
			
			List<University> savedSchools = db.getSavedSchoolsWithInfo(testUName);
			assertTrue(savedSchools.size() > 0);
			assertEquals(TEST_UNIVERSITY, savedSchools.get(0).getSchool());
	
			boolean result = db.removeSavedSchool(testUName, TEST_UNIVERSITY);
			assertTrue(result);
			
	
			savedSchools = db.getSavedSchoolsWithInfo(testUName);
			assertEquals(0, savedSchools.size());
		} catch (CMCException e) {
			fail("Exception occurred while testing remove saved school: " + e.getMessage());
		}
	}

}
