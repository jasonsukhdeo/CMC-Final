package cmc.frontend;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import cmc.backend.DatabaseController;
import entities.User;
import junit.framework.Assert;

@SuppressWarnings("deprecation")
public class UserInteractionTest {

	private UserInteraction ui;
	private DatabaseController db;
	private User testUser;
	private String testUName = "testUName";
	private String testPass = "testPass";
	private String testFName = "testFName";
	private String testLName = "testLName";
	
	/**
	 * @throws java.lang.Exception
	 */
	@Before
	public void setUp() throws Exception {
		ui = new UserInteraction();
		db = new DatabaseController();
		testUser = new User(testUName, testPass, testFName, testLName, 'Y', null);
		db.addUser(testUser);
	}

	/**
	 * @throws java.lang.Exception
	 */
	@After
	public void tearDown() throws Exception {
		db.removeUser(testUName);
	}

	@Test
	public void loginTest() {
		Assert.assertEquals(true, ui.login(testUser.getUsername(), testUser.getPassword()));
		Assert.assertEquals(false, ui.login(testUser.getUsername(), "faker"));
		Assert.assertEquals(false, ui.login("faker", testUser.getPassword()));
	}
}
