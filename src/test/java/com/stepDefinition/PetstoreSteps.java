package com.stepDefinition;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.slf4j.Logger;

import com.baseSteps.BaseSteps;
import com.baseSteps.MyLog;
import com.baseSteps.RequestBuilder;
import com.parameters.JsonUtil;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class PetstoreSteps {
	
	static int petid;
	
	static String username;
	
	Response response;
	
	public static Logger log = MyLog.getLogger(PetstoreSteps.class);
	
	
	 /*----------------------Scenario 1 - 6----------------------------------
	 * Created by: N Krithika
	 * Reviewed by:
	 * Description: 
	 * 1 - POST A PET
	 * 2 - GET A PET BY PETID
	 * 3 - GET A PET BY STATUS - NEGATIVE TEST
	 * 4 - POST AN USER USING A LIST
	 * 5 - PUT AN USER
	 * 6 - GET AN USER USING USERNAME*/
	
	//TESTS
	
	@Then("I must receive response code as {int}")
	public void response_code_test(Integer statusCode) {
		assertEquals(response.getStatusCode(), statusCode, Hooks.scenario.getName() + " - failed");
		
		Hooks.test.info("Response code - " + response.getStatusCode());
	}

	@Then("I must receive response text as {string}")
	public void response_text_test(String responseText) {
	    
		assertTrue(response.getStatusLine().contains(responseText), Hooks.scenario.getName() + " - failed");
		
		Hooks.test.info("Response message - " + response.getStatusLine());
	}
	
	//PET
	
	@Given("I send POST pet request to {string} with requestbody from {string}")
	public void post_pet_request(String endpoint, String jsonFileName) {
	    
		String reqbody = JsonUtil.readJsonFile(BaseSteps.jsontestfile + jsonFileName);
        
        response = RequestBuilder.getRequestSpec()
        		.body(reqbody)
        		.post(endpoint);
        
        log.info("post pet - endpoint initiated");
        
        Hooks.test.info("post pet - endpoint initiated");
        
        petid = response.jsonPath().getInt("id");
         
        log.info(Hooks.scenario.getName() + " id : " + petid);
        
        log.info("Response : " + response.prettyPrint());
	}
	
	
	@Given("I send a GET request to {string} with petId")
	public void get_pet_request(String endpoint) {
	    
		String finalendpt = endpoint + "/" + petid;
		
		response = RequestBuilder.getRequestSpec()
				.get(finalendpt);
		
		log.info("get pet - endpoint initiated");
        
        Hooks.test.info("get pet - endpoint initiated");
		
		log.info("===============================================");
		
	}
	
	
	@Given("I send a GET request to {string} with status as {string}")
	public void get_pet_request_with_status(String endpoint, String status) {
	    
		String finalendpt = endpoint + "/" + status;
		
		response = RequestBuilder.getRequestSpec()
				.get(finalendpt);
		
		log.info("get pet - endpoint initiated");
        
        Hooks.test.info("get pet - endpoint initiated");
		
		log.info("===============================================");
		
	}
	
	//USER
	
	@Given("I send POST user request to {string} with requestbody from {string}")
	public void post_user_request(String endpoint, String jsonFileName) {
	    
		String reqbody = JsonUtil.readJsonFile(BaseSteps.jsontestfile + jsonFileName);
		System.out.println(reqbody);
        
        response = RequestBuilder.getRequestSpec()
        		.body(reqbody)
        		.post(endpoint);
        
        log.info("post user - endpoint initiated");
        
        Hooks.test.info("post user - endpoint initiated");
        
        //username = response.jsonPath().getString("username");
        
        JsonPath js = new JsonPath(reqbody);
        
        username = js.getString("username");
         
        log.info("username : " + username);
        
        log.info("Response : " + response.prettyPrint());
	}

	@Given("I send PUT request to {string} with username and requestbody from {string}")
	public void put_user_request(String endpoint, String jsonFileName) {
	    
		String reqbody = JsonUtil.readJsonFile(BaseSteps.jsontestfile + jsonFileName);
        
		String finalendpt = endpoint + "/" + username;
       
		response = RequestBuilder.getRequestSpec()
        		.body(reqbody)
        		.header("api_key", BaseSteps.value)
        		.put(finalendpt);
        
        log.info("put user - endpoint initiated");
        
        Hooks.test.info("put user - endpoint initiated");
        
        JsonPath js = new JsonPath(reqbody);
        
        username = js.getString("username");
        
        log.info("username : " + username);
		
        log.info("Response : " + response.prettyPrint());
		
	}
	
	@Given("I send a GET user request to {string} with username")
	public void get_user_request(String endpoint) {
	
		String finalendpt = endpoint + "/" + username;
		
		response = RequestBuilder.getRequestSpec()
				.get(finalendpt);
		
		log.info("get user - endpoint initiated");
        
        Hooks.test.info("get user - endpoint initiated");
		
		log.info("===============================================");
	}

}