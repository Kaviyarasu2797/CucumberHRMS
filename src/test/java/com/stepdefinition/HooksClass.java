package com.stepdefinition;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class HooksClass {
    static WebDriver driver;
    @Before
	public void browserSetup() {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://sureshitacademy.in/hrms/login.php");
		System.out.println("Browser Launched");
		
		
	}
    @After
    public void tearDown() {
		

        if (driver != null) {
            driver.quit();
        }
    	System.out.println("Browser closed");

	}
	
}
