package systemTests;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import cmc.backend.AccountController;
import cmc.backend.DatabaseController;
import cmc.backend.SearchController;
import entities.User;

public class RemoveSavedSchoolTest {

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
        db.removeUser(testUname);
        
    }

    @Test
    public void testRemoveSavedSchool() throws Exception {
        
        testSearchController.saveSchool(testUname, "AUGSBURG");
  
        Assert.assertEquals(true, testSearchController.removeSavedSchool(testUname, "AUGSBURG"));
    }

    @Test
    public void testRemoveNonExistentSavedSchool() throws Exception {
   
        Assert.assertEquals(false, testSearchController.removeSavedSchool(testUname, "NONEXISTENT"));
    }

    @Test
    public void testRemoveSavedSchoolNonExistentUser() throws Exception {
     
        Assert.assertEquals(false, testSearchController.removeSavedSchool("nonexistent", "AUGSBURG"));
    }

    @Test
    public void testRemoveSavedSchoolNullInputs() throws Exception {
     
        Assert.assertEquals(false, testSearchController.removeSavedSchool(null, "AUGSBURG"));
        
     
        Assert.assertEquals(false, testSearchController.removeSavedSchool(testUname, null));
    }

    @Test
    public void testRemoveSavedSchoolEmptyInputs() throws Exception {
 
        Assert.assertEquals(false, testSearchController.removeSavedSchool("", "AUGSBURG"));
        
 
        Assert.assertEquals(false, testSearchController.removeSavedSchool(testUname, ""));
    }
} 
