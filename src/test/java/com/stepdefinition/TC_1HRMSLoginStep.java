package com.stepdefinition;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;


import com.pages.HRMSLoginPage;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class TC_1HRMSLoginStep {
	
	  static WebDriver driver;
	  HRMSLoginPage loginpage ;
	  
	@Given("User is on HRMS webpage")
	public void user_is_on_hrms_webpage() {
	    
		driver= HooksClass.driver;
		loginpage = new HRMSLoginPage(driver);
		System.out.println("user is on HRMS webpage");
	    
		
	}
	@When("User enter {string} and {string}")  
	public void user_enter_and(String username, String password) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		loginpage.getTxtUsername().sendKeys(username);
		loginpage.getTxtPassword().sendKeys(password);
	}
	@When("User click login button")
	public void user_click_login_button() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    loginpage.getLoginBtn().click();
	}
	@Then("User verify login success message {string}")
	public void user_verify_login_success_message(String expMessage) {
	    String actMsg = loginpage.getActMsg().getText();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    System.out.println("Actual Message :" + actMsg);
	    Assert.assertEquals(expMessage, actMsg);
	    
		
	}
	
	
	@When("User click Enter key")
	public void user_click_enter_key() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		loginpage.getTxtPassword().sendKeys(Keys.ENTER);
	}
	
	
	
	
	@Then("User verify login success unmessage {string}")
	public void user_verify_login_success_unmessage(String errormessage) {
		String actError = loginpage.getErrorMsg().getText();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Actual Error message :" + actError);
		Assert.assertEquals(actError, errormessage);	
		System.out.println("executed successfully");
		driver.close();
	}

	
	
}
