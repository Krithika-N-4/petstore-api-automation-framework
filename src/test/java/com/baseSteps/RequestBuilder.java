package com.baseSteps;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class RequestBuilder {
	
	public static RequestSpecification getRequestSpec() {
		
		return RestAssured
				.given()
				.baseUri(BaseSteps.baseuri)
				.header("Content-Type", "application/json");
	}

}