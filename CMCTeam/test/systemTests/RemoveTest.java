package systemTests;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import cmc.backend.AccountController;
import cmc.backend.DatabaseController;
import cmc.backend.SearchController;
import entities.User;

public class RemoveTest {

	private static AccountController testAccountController;
	private static SearchController testSearchController;
	private static DatabaseController db;
	private static String testUname = "tester";
	private static String testPass = "passer";
	private static String testFName = "Test";
	private static String testLName = "User";
	private static User user;
	
	@Before
	public void setUp() throws Exception {
		testSearchController = new SearchController();
		testAccountController = new AccountController();
		db = new DatabaseController();
		user = new User(testUname, testPass, testLName, testFName, 'Y', null);
		db.addUser(user);
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testRemoveUser() throws Exception {
		
		Assert.assertEquals(true, testAccountController.removeUser(testUname));	
		}

	@Test
	public void testSavedSchoolRemoveUser() throws Exception {
		
		testSearchController.saveSchool(testUname,"AUGSBURG");
		Assert.assertEquals(true, testAccountController.removeUser(testUname));
		}
}
