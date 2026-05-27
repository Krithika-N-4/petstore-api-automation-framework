# Petstore API Automation Framework

A REST API Automation Testing Framework developed using Java, Rest Assured, Cucumber BDD, TestNG, and Maven for testing the Swagger Petstore APIs.

## Project Overview

This framework automates API test scenarios for the Swagger Petstore application:
https://petstore.swagger.io/

The framework supports:
- API request validation
- Response validation
- Positive and negative test scenarios
- JSON-driven test data
- Custom reporting
- Logging
- Reusable request specifications

## Tech Stack

- Java
- Rest Assured
- Cucumber BDD
- TestNG
- Maven
- SLF4J Logger
- Extent Reports
- JSON

## Framework Features

- BDD framework using Cucumber feature files
- JSON-based request payload management
- Page Object Model (POM)-style reusable framework structure
- Custom Extent Report generation
- Logging using SLF4J
- Reusable request builder methods
- API response validation
- Scenario-based execution using TestNG runner

## Project Structure

```text
src/test/java
 ├── com.baseSteps
 ├── com.parameters
 ├── com.stepDefinition
 └── com.testRunner

src/test/resources
 ├── Features
 ├── JsonData
 └── PropertyFiles

```

---

## Test Scenarios Covered

### Pet APIs
1. Create a Pet
2. Get Pet by Pet ID
3. Get Pet by Status (Negative Test)

### User APIs
4. Create User
5. Update User
6. Get User by Username

## Sample Tools & Concepts Used

- Cucumber BDD
- REST API Testing
- Request/Response Validation
- Status Code Validation
- JSON Payload Handling
- Logging & Reporting
- Test Automation Framework Design

## How to Run the Project

### Clone Repository
```bash
git clone https://github.com/Krithika-N-4/petstore-api-automation-framework.git
```

### Run Tests
```bash
mvn test
```

---

## Reporting

The framework generates:
- Execution Logs
- Extent Reports

## Execution Logs

The framework uses SLF4J logging for tracking API execution flow, request handling, and test status.

### Sample Log Output

```text
03-05-2026_12:15:07 [main] INFO  com.baseSteps.BaseSteps - Starting test: Create a pet
03-05-2026_12:15:12 [main] INFO  com.stepDefinition.PetstoreSteps - post pet - endpoint initiated
03-05-2026_12:15:13 [main] INFO  com.stepDefinition.PetstoreSteps - Create a pet id : 219
03-05-2026_12:15:13 [main] INFO  com.baseSteps.BaseSteps - Test Passed - Create a pet
```

## Screenshots

### Sample Report

<img width="1915" height="930" alt="image" src="https://github.com/user-attachments/assets/d092c35c-faa3-4810-9048-11cd0952910f" />

### Sample Log 

<img width="1574" height="867" alt="image" src="https://github.com/user-attachments/assets/b8358053-afa7-4b68-96d7-9281d53ad1a5" />

## Author

N Krithika 
