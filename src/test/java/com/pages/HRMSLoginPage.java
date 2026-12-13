package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HRMSLoginPage {
    WebDriver driver;
    
    public HRMSLoginPage(WebDriver driver) {
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
   

	@FindBy(name="txtUserName")
	WebElement txtUsername;

	public WebElement getTxtUsername() {
		return txtUsername;
	}




	public WebDriver getDriver() {
		return driver;
	}



	public WebElement getTxtPassword() {
		return txtPassword;
	}


	public WebElement getActMsg() {
		return actMsg;
	}

	public WebElement getErrorMsg() {
		return errorMsg;
	}


	@FindBy(name="txtPassword")
	WebElement txtPassword;
	
    @FindBy(name="Submit")
    WebElement loginBtn;
    
    public WebElement getLoginBtn() {
		return loginBtn;
	}


	@FindBy(xpath="//li[text()='Welcome sureshit']")
    WebElement actMsg;
    
    @FindBy(xpath="//font[text()='Invalid Login']")
    WebElement errorMsg;

	
	
  
	
	
	
	
}
