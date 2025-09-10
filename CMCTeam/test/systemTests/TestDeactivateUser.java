package systemTests;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import cmc.CMCException;
import cmc.backend.AccountController;
import cmc.backend.DatabaseController;
import entities.User;
import junit.framework.Assert;

/*
 * Author - Sean VanWychen
 * This class tests in detail, using white box testing, tests if deactivate user is working as intended. 
 * Why use white box?
 * White box testing seemed to work best due to the limited amount of outcomes and input that could be tested in this class
 */
@SuppressWarnings("deprecation")
public class TestDeactivateUser {
	User toBeDeacivatedUser = new User("TestUser1", "password", "test", "User", 'Y', null);
	User deactivatedUser = new User("TestUser2", "password", "test1", "User", 'N', null);
	private DatabaseController db;
	private AccountController ac;
	
	/*
	 * Before adds uses in to database and to allow for testing of test users in database
	 */
	@Before
	public void setUp() throws Exception {
		db = new DatabaseController();
		ac = new AccountController();
		db.addUser(toBeDeacivatedUser);
		db.addUser(deactivatedUser);
	}

	/**
	 * After removes users that where created in setup and ensure that they will not remain in database after testing
	 */
	@After
	public void tearDown() throws Exception {
		db.removeUser(toBeDeacivatedUser.getUsername());
		db.removeUser(deactivatedUser.getUsername());
	}
	

	/*
	 * tests has all functions properly and user is deactivated
	 */
	@Test
	public void testUserDeacivateWorks() throws CMCException {
		Assert.assertTrue(ac.login(toBeDeacivatedUser.getUsername(), toBeDeacivatedUser.getPassword()) != null);
		db.deactivateUser(toBeDeacivatedUser.getUsername());
		Assert.assertTrue(ac.login(toBeDeacivatedUser.getUsername(), toBeDeacivatedUser.getPassword()) == null);
	}
	
	
	/*
	 * This test fails after method does not find a user to deactivate 
	 */
	@Test
	public void testFailsToFindUser() throws CMCException {
		try {
		ac.deactivateUser("FailUser");
		fail("User should not have been found");
		}catch (CMCException e) {
			Assert.assertTrue(true);
		}
		
	}
	


}
