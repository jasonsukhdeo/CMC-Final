package regression;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import cmc.CMCException;
import cmc.backend.AccountController;
import cmc.backend.DatabaseController;
import entities.Account;
import entities.User;
import mockDB.MockDatabaseController;

public class LoginTest {

	private static Account testUser;
	private static AccountController testAccountController;
	private static DatabaseController db;
	private static String testUname = "testuser";
	private static String testPass = "passer";
	private static String testFName = "Tester";
	private static String testLName = "Smith";
	private static User user;

	//switches from CMC db to a fake db using ArrayList<>
	private void switchToMock() {
		MockDatabaseController mockedDBC = new MockDatabaseController();
		this.testAccountController.injectMock(mockedDBC);
		this.db = mockedDBC;
	}
	
	@Before
	public void setUp() throws Exception {
 		db = new DatabaseController();
 		testAccountController = new AccountController();
 		switchToMock(); //switches from CMC db to a fake db using ArrayList<>
 		user = new User(testUname, testPass, testFName, testLName, 'Y', null);
		db.addUser(user);
 		Account userData = db.getUser(testUname);
 		testUser = userData;
	}


	@After
	public void tearDown() throws Exception {
		db.removeUser(testUname);
	}

	@Test
	public void testLogin() throws CMCException {
		Assert.assertNotEquals(null, testAccountController.login(testUser.getUsername(), testUser.getPassword()));
		db.deactivateUser(testUname);
		Assert.assertEquals(null, testAccountController.login(testUser.getUsername(), testUser.getPassword()));
	}

}
