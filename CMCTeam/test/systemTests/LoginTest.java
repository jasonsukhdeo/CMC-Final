package systemTests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import cmc.backend.AccountController;
import cmc.backend.DatabaseController;
import entities.User;
import junit.framework.Assert;
import mockDB.MockDatabaseController;

/*
 * Author - Aaron Strunk
 * This class tests in detail, using black box testing, tests if login is working as intended. 
 * Black box because I looked at the parameters and tried a successful login, 
 * an incorrect username, and an incorrect password.
 */

@SuppressWarnings("deprecation")
public class LoginTest {

	private AccountController ac;
	private DatabaseController db;
	private User testUser;
	private String testUName = "testUName";
	private String testPass = "testPass";
	private String testFName = "testFName";
	private String testLName = "testLName";
	
	//switches from CMC db to a fake db using ArrayList<>
		private void switchToMock() {
			MockDatabaseController mockedDBC = new MockDatabaseController();
			this.ac.injectMock(mockedDBC);
			this.db = mockedDBC;
		}
		
	@Before
	public void setUp() throws Exception {
		ac = new AccountController();
		db = new DatabaseController();
		switchToMock();	//switches from CMC db to a fake db using ArrayList<>
		testUser = new User(testUName, testPass, testFName, testLName, 'Y', null);
		db.addUser(testUser);
	}

	@After
	public void tearDown() throws Exception {
		db.removeUser(testUName);
	}

	@Test
	public void loginTest() {
		Assert.assertNotNull(ac.login(testUser.getUsername(), testUser.getPassword()));
		Assert.assertEquals(null, ac.login(testUser.getUsername(), "testpasS"));
		Assert.assertEquals(null, ac.login("testUname", testUser.getPassword()));	}

}
