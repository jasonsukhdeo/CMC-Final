package regression;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;


import cmc.CMCException;
import cmc.backend.DatabaseController;
import cmc.frontend.UserInteraction;
import entities.User;

public class EditProfileTest {
private static DatabaseController db;
private static UserInteraction ui;
private static String UNAME ="Iuser";

private static String UPASS = "user";
private static String NEWPASS ="auser";
private static String FNAME ="Isai";
private static String LNAME = "Ayala";
//private static Object x = null;
private static String NEWFNAME= "Isaias";
private static String NEWLNAME= "Ayalan";





	@Before
	public void setUp() throws Exception {

		db = new DatabaseController();
		ui = new UserInteraction();
		
		db.addUser("UNAME", "UPASS",'Y', "FNAME","LNAME");
		boolean loginResult = ui.login(UNAME, UPASS);
		assertTrue(loginResult);
      }


	@After
	public void tearDown() throws Exception {
		db.removeUser(UNAME);
      }

	@Test
	public void testEditFname() throws CMCException {
		User u = db.getUser(UNAME);
		assertEquals(FNAME,u.getFirstName());           
		boolean x =  ui.editFirstName(UNAME,NEWFNAME);
		assertTrue(x);
		u = db.getUser(UNAME);
		assertEquals(NEWFNAME,u.getFirstName());
     	 }

	@Test
	public void testEditLname() throws CMCException {
		User u = db.getUser(UNAME);
		assertEquals(LNAME,u.getLastName());

		boolean x = ui.editLastName(LNAME, NEWLNAME);
		assertTrue(x);
		u = db.getUser(UNAME);
		assertEquals(NEWLNAME,u.getLastName());
      }
	@Test
	public void testEditPass() throws CMCException {
		User u = db.getUser(UNAME);
		assertEquals(UPASS,u.getPassword());

		boolean x = ui.editPass(UPASS,NEWPASS);
		assertTrue(x);
		u = db.getUser(UNAME);
		assertEquals(NEWPASS, u.getPassword());
      }








}