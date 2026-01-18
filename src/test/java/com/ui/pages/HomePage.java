package com.ui.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.constants.Browser;
import static com.constants.Env.*;
import com.utility.BrowserUtility;
import com.utility.JSONUtility;
import com.utility.LoggerUtility;

import static com.utility.PropertiesUtil.*;

public final class HomePage extends BrowserUtility {
	Logger logger = LoggerUtility.getLogger(this.getClass());
	public HomePage(Browser browserName) {
		super(browserName); //To call the parent class constructor from child constructor
	//	goToWebsite(readProperty(QA, "URL")); //pass a data from properties file
		goToWebsite(JSONUtility.readJSON(QA).getUrl()); //pass a data from json file
		maximizeWindow();
		// TODO Auto-generated constructor stub
	}


	private static final By SIGN_IN_LINK_LOCATOR = By.xpath("//a[contains(text(),'Sign in')]"); //if any variable be final is going to be static
	//in page object void return type can not be used
	public LoginPage goToLoginPage() {
		logger.info("Trying to performing click to go to Sign in Page");
		clickOn(SIGN_IN_LINK_LOCATOR);
		LoginPage loginPage = new LoginPage(getDriver());
		return loginPage;
	}
}