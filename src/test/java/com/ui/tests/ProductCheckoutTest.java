package com.ui.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static com.constants.Size.*;
import com.ui.pages.MyAccountPage;
import com.ui.pages.SearchResultPage;
import com.utility.FakeAddressUtility;

@Listeners({com.ui.listeners.TestListener.class})

public class ProductCheckoutTest extends TestBase{

	private  MyAccountPage myAccountPage;
	private SearchResultPage searchResultPage;
	private static final String SEARCH_TERM ="Printed Summer Dress";
	
	@BeforeMethod(description="User login into the application and search for a product")
	public void setUp() {
		searchResultPage = homePage.goToLoginPage().doLoginWith("focofo1940@jparksky.com","Sachin@1994")
				.searchForProduct(SEARCH_TERM);
		
	}
	
	
	@Test(description="Verify if the login user is able to buy a dress", groups = {"e2e","smoke","sanity"})
	public void checkoutTest()
	{
	String result = searchResultPage.clickOnTheProductAtIndex(1).changeSize(L).addToCartButon().proceedToCheckout()
		.goToConfirmAddressPage().goToShippmentPage().goToPaymentPage().makePaymentButton();
	System.out.println(result);
	Assert.assertTrue(result.contains("complete"));
	}
	
}
