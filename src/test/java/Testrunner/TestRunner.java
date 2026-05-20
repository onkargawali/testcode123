package Testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
 
@CucumberOptions(
	    features = "src/test/resources/Feature",
	   // glue = {"com.stepDefinitionTestNG", "com.hooks"},
	    		 glue = {"step_deifinitions"},
	    				 plugin = {
	    						    "pretty",
	    						    "html:target/Cucumber.html",
	    						    "json:target/cucumber.json",
	    						    "junit:target/cucumber.xml"
	    						   // "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	    						},
	    monochrome = true,
	    tags = "@LoginPass"
	)
 
 
	public class TestRunner extends AbstractTestNGCucumberTests
	{
			
	}