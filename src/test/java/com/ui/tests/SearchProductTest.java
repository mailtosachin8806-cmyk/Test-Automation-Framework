package com.ui.tests;

import static com.constants.Browser.*;
import static org.testng.Assert.*;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.ui.pages.HomePage;
import com.ui.pages.MyAccountPage;
import com.ui.pojo.User;
import com.utility.LoggerUtility;


@Listeners({com.ui.listeners.TestListener.class})
public class SearchProductTest extends TestBase{
	
	private  MyAccountPage myAccountPage;
	private static final String SEARCH_TERM = "Printed Summer Dress";
	@BeforeMethod(description="Valid user login into the application")
	public void setUp() {
		myAccountPage=	homePage.goToLoginPage().doLoginWith("focofo1940@jparksky.com","Sachin@1994");
	}
	
	@Test(description = "Verify if the login user search for product and correct products should be get",
			groups= {"e2e","sanity"})
	public void verifyproductSeatchTest()
	{
//	String data	= myAccountPage.searchForProduct("Printed Summer Dress").getSearchResultTitle();
//	System.out.println(data);
	//	myAccountPage.searchForProduct(SEARCH_TERM).getAllDressesName(SEARCH_TERM);
		
	  boolean actualResult =	myAccountPage.searchForProduct(SEARCH_TERM).isSearchTermPresentInProductList(SEARCH_TERM);
		Assert.assertEquals(actualResult, true);
	}

	
}
