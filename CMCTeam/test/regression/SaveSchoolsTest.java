package regression;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import cmc.backend.DatabaseController;
import cmc.backend.SearchController;
import entities.User;
import mockDB.MockDatabaseController;

public class SaveSchoolsTest {

	private static SearchController sc;
	private static DatabaseController db;
	private static String testUname = "testuname";
	private static String testPass = "testpass";
	private static String testFName = "Test";
	private static String testLName = "User";
	private static User user;
		
	@Before
	public void setUp() throws Exception {
		
		db = new DatabaseController();
		sc = new SearchController();
		user = new User(testUname, testPass, testFName, testLName, 'Y', null);
		db.addUser(user);
	}

	@After
	public void tearDown() throws Exception {
		db.removeUser(testUname);
	}

	@Test
	public void testDbSaveSchool() {
		db.saveSchool(testUname, "AUGSBURG");
		Assert.assertEquals(false, sc.saveSchool(testUname,"AUGSBURG"));
	}


}
