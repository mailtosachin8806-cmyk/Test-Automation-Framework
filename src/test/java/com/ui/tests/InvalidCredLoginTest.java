package com.ui.tests;

import static com.constants.Browser.*;
import static org.testng.Assert.*;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.ui.pages.HomePage;
import com.ui.pojo.User;
import com.utility.LoggerUtility;


@Listeners({com.ui.listeners.TestListener.class})
public class InvalidCredLoginTest extends TestBase{
	
	Logger logger = LoggerUtility.getLogger(this.getClass());
	private static final String INVALD_EMAIL_ADDRESS = "sacdfrtg@gmail.com"; 
	private static final String INVALD_PASSWORD = "789543";
	@Test(description="Verify with invalid user is able to login into application and getting authentication error", groups= {"e2e","sanity","smoke"})
	public void loginTest() {
		
		assertEquals(homePage.goToLoginPage().doLoginWithInvalidCredentials(INVALD_EMAIL_ADDRESS, INVALD_PASSWORD)
				.getErrorMessage(), "Authentication failed.");
	}

	
}
