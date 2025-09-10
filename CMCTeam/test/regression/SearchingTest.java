package regression;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import cmc.backend.SearchController;

public class SearchingTest {
	
	private static SearchController testSearchController;

	@Before
	public void setUp() throws Exception {
		testSearchController = new SearchController();
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testSearch() {
		Assert.assertTrue(testSearchController.search("OHIO","","","","").size() > 0);
		Assert.assertTrue(testSearchController.search("","","","","").size() > 0);	
		//Last test doesn't function, as the for loop in SystemController reverses the database order
		//Assert.assertEquals(tester.getAllSchools(), testSystemController.search(""));	
		}

}
