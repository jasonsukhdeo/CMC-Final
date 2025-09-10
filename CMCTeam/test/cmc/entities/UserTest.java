package cmc.entities;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import entities.Admin;
import entities.University;
import entities.User;
import java.util.List;


public class UserTest {
	private static User testUser;
	private static Admin testAdmin;

	private static String testUname = "testuname";
	private static String testPass = "testpass";
	private static String testFName = "Test";
	private static String testLName = "AUser";
	private static char activated = 'Y';
	private static List<University> UList =  null;

	@Before
	public void setUp() throws Exception {
		testUser = new User(testUname, testPass, testFName, testLName, activated, UList);
		testAdmin = new Admin(testUname, testPass, testFName, testLName, activated);
	}

	@After
	public void tearDown() throws Exception {
		// No database use for unit testing this class, so nothing to "tear down"!
	}
	
	@Test
	public void testConstructor() {
		Assert.assertEquals(testFName, testUser.getFirstName());
		Assert.assertEquals(testLName, testUser.getLastName());
		// ...
		Assert.assertEquals('Y', testUser.getActivated());
	}

	@Test
	public void testIsAdmin() {
		Assert.assertFalse(testUser.isAdmin());
		Assert.assertTrue(testAdmin.isAdmin());
	}

}
