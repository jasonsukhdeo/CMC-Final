/**
 * 
 */
package cmc.backend;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import mockDB.MockDatabaseController;
import entities.User;
import junit.framework.Assert;

/**
 * 
 */
@SuppressWarnings("deprecation")
public class AccountControllerTest {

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
	
	/**
	 * @throws java.lang.Exception
	 */
	@Before
	public void setUp() throws Exception {
		ac = new AccountController();
		db = new DatabaseController();
		switchToMock(); //switches from CMC db to a fake db using ArrayList<>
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
		Assert.assertNotNull(ac.login(testUser.getUsername(), testUser.getPassword()));
		Assert.assertEquals(null, ac.login(testUser.getUsername(), "faker"));
		Assert.assertEquals(null, ac.login("faker", testUser.getPassword()));	
	}

}
