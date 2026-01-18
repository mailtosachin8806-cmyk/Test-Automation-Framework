//package com.ui.tests;
//
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import com.utility.BrowserUtility;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//public class LoginTest {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		WebDriver driver = new ChromeDriver();
//		
//		
//		BrowserUtility browserUtility = new BrowserUtility(driver);
//		browserUtility.goToWebsite("http://www.automationpractice.pl/index.php");
//		browserUtility.maximizeWindow();
//	//	driver.get("http://www.automationpractice.pl/index.php");
//		//By is a abstract class and it is having a static method. So no need to create a object for the by class.
//		By signInLinkLocator = By.xpath("//a[contains(text(),'Sign in')]");
//		browserUtility.clickOn(signInLinkLocator);
//		
//		By emailTextBoxLocator= By.id("email");
//		WebElement emailTextBoxWebElement = driver.findElement(emailTextBoxLocator);
//		browserUtility.enterText(emailTextBoxLocator, "browserUtility");
//		
//		By passwordTextBoxLocator = By.id("passwd");
//		browserUtility.enterText(passwordTextBoxLocator, "Sachin@1994");
//		
//		By submitLoginButtonLocator = By.id("SubmitLogin");
//		browserUtility.clickOn(submitLoginButtonLocator);
//		
//		System.out.println("Use login is successfully");
//		driver.quit();
//	}
//
//}
