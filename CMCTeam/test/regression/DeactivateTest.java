package regression;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import cmc.CMCException;
import cmc.backend.AccountController;
import cmc.backend.DatabaseController;
import entities.User;
import mockDB.MockDatabaseController;
public class DeactivateTest {
	
	private AccountController theAccountController;
	private static DatabaseController db;
	private static String testUname = "testuser";
	private static String testPass = "passer";
	private static String testFName = "Tester";
	private static String testLName = "Smith";
	private static User user;
	
	//switches from CMC db to a fake db using ArrayList<>
	private void switchToMock() {
		MockDatabaseController mockedDBC = new MockDatabaseController();
		this.theAccountController.injectMock(mockedDBC);
		this.db = mockedDBC;
	}
	
	@Before
	public void setUp() throws Exception {
		this.theAccountController = new AccountController();
		db = new DatabaseController();
		switchToMock();	//switches from CMC db to a fake db using ArrayList<>
		user = new User(testUname, testPass, testFName, testLName, 'Y', null);
		db.addUser(user);
	}

	@After
	public void tearDown() throws Exception {
		db.removeUser(testUname);
	}

	@Test
	public void testDeactivate() throws CMCException {
		Assert.assertNotEquals(null, theAccountController.login(user.getUsername(), user.getPassword()));
		Assert.assertEquals('Y', user.getActivated());
        this.theAccountController.deactivateUser(user.getUsername());
        Assert.assertEquals(null, theAccountController.login(user.getUsername(), user.getPassword()));
                
        
		
		
		}

}
