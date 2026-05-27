package com.stepDefinition;

import java.io.FileNotFoundException;
import java.io.IOException;

import com.baseSteps.BaseSteps;
import com.baseSteps.ExtentManager;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import io.restassured.RestAssured;

public class Hooks extends BaseSteps {
	
	public static Scenario scenario;

	@BeforeAll
	public static void setUp() 
	{
		try {
			
			readConfigProperties();
			
			extent = ExtentManager.getInstance();
			
//			RestAssured.baseURI = baseuri;
			
			RestAssured.useRelaxedHTTPSValidation();
			//SSLHandshakeException
		}
		catch (FileNotFoundException fofe) {
			log.info("File not found");
		}
		catch (IOException ioe) {
			log.info("File not found");
		}
		
	}
	
	@Before
	public void initializeScenario(Scenario sc) {
		
		scenario = sc;
		
		test = extent.createTest(sc.getName());
		
		test.info("Starting test: " + sc.getName());
		
		log.info("Starting test: " + sc.getName());
	}
	
	@After
	public void finalizeScenario(Scenario sc) {
		
		if (sc.isFailed()) {
			
			log.error("Test Failed - " + sc.getName());
			log.info("===============================================");
			test.fail("Test Failed - " + sc.getName());
		}
		
		else {
			
			log.info("Test Passed - " + sc.getName());
			log.info("===============================================");
			test.pass("Test Passed - " + sc.getName());
		}
	}
	
	@AfterAll
	public static void tearDown() {
		
		if(extent != null) {
			extent.flush();
		}
	}
	
}
