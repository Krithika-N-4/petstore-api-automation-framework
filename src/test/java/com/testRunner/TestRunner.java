package com.testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/Features",
		glue = "com.stepDefinition",
		plugin = {"pretty", "html:target/cucumber-reports.html"},
		monochrome = true
		//tags = "not @regression and @smoke"
		)

public class TestRunner extends AbstractTestNGCucumberTests {

	
}