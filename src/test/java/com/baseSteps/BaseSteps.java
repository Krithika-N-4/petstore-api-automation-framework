package com.baseSteps;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.restassured.path.json.JsonPath;


public class BaseSteps {
	
	public static String baseuri, jsontestfile, value;
	public static WebDriver driver;
	
	public static ExtentReports extent;
	public static ExtentTest test;
	
	public static Logger log = MyLog.getLogger(BaseSteps.class); //= MyLog.getLogger(BaseCodes.class);

	public static void readConfigProperties() throws FileNotFoundException, IOException {
			
			InputStream file = new FileInputStream("src/test/resources/PropertyFiles/config.properties");
			
			Properties prop = new Properties();
			
			prop.load(file);
			
			baseuri = prop.getProperty("baseuri");
			
			jsontestfile = prop.getProperty("jsontestdatapath");
			
			value = prop.getProperty("value");
			
			log.info("Baseuri loaded");
	}
	
	
	public static String getValueFromJson(String json, String key) {
		JsonPath jsonpath = new JsonPath(json);
		return jsonpath.getString("[0]." + key);
	}
		
}