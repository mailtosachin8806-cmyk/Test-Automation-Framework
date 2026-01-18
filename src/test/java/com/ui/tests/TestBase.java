package com.ui.tests;

import static com.constants.Browser.CHROME;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ui.pages.HomePage;
import com.utility.BrowserUtility;
import com.utility.LoggerUtility;

public class TestBase {
	
	protected HomePage homePage;
	Logger logger = LoggerUtility.getLogger(this.getClass());
	@BeforeMethod(description="load the homepage of websites")
	public void setup() {
		homePage = new HomePage(CHROME);
		logger.info("load the homepage of websites");
		
	}
	
	public BrowserUtility getInstance() {
		return homePage;
	}
	
	@AfterMethod(description="load the homepage of websites")
	public void tearDown() {
		homePage.closeWindow();
		logger.info("load the homepage of websites");
		
	}
	
}
