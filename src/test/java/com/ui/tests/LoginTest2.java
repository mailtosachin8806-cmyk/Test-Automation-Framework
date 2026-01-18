package com.ui.tests;

import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;
import static com.constants.Browser.*;
public class LoginTest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//WebDriver driver = new ChromeDriver();		
		HomePage homePage = new HomePage(CHROME);
		LoginPage loginPage = homePage.goToLoginPage();
		loginPage.doLoginWith("focofo1940@jparksky.com", "Sachin@1994");
	}

}
