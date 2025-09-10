package cmc.all;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

import cmc.backend.AccountControllerTest;
import cmc.backend.DatabaseControllerTest;
import cmc.backend.SearchControllerTest;
import cmc.backend.UniversityControllerTest;
import cmc.entities.UserTest;
import cmc.frontend.UserInteractionTest;
import regression.DeactivateTest;
import regression.LoginTest;
import regression.SaveSchoolsTest;
import regression.SearchingTest;
import systemTests.RemoveSavedSchoolTest;
import systemTests.RemoveTest;
import systemTests.TestDeactivateUser;

@RunWith(Suite.class)

/*
 * When you make a new test class, add it to the test suite classes
 */
@SuiteClasses({AccountControllerTest.class, DatabaseControllerTest.class, SearchControllerTest.class, UniversityControllerTest.class, 
	UserTest.class, UserInteractionTest.class,
	DeactivateTest.class, LoginTest.class, SaveSchoolsTest.class, SearchingTest.class,
	RemoveSavedSchoolTest.class, RemoveTest.class, TestDeactivateUser.class})

public class AllTests {


}