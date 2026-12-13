package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Eclipse2024\\CucumberHRMS\\src\\test\\resources\\Features\\TC1_HRMSLogin.feature" ,
 glue= {"com.stepdefinition"} ,plugin= {"pretty", "html:target/HtmlReport/cucumber-reports.html"} 
 )
public class TestRunner {

}
