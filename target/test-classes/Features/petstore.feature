Feature: Petstore Feature

     #-------------------------------Scenario 1 - 6----------------------------------
	 # Created by: N Krithika
	 # Reviewed by:
	 # Description: 
	 # 1 - POST A PET
	 # 2 - GET A PET BY PETID
	 # 3 - GET A PET BY STATUS - NEGATIVE TEST
	 # 4 - POST AN USER USING A LIST
	 # 5 - PUT AN USER
	 # 6 - GET AN USER USING USERNAME

	# PET	
	#1	 
	Scenario: Create a pet
	  Given I send POST pet request to "/pet" with requestbody from "createpetdata.json"
	  Then I must receive response code as 200
	  And I must receive response text as "OK"
	
	#2
	Scenario: Get a pet by petId
	  Given I send a GET request to "/pet" with petId
	  Then I must receive response code as 200
	  And I must receive response text as "OK"
	
	#3
	Scenario: Get a pet by status - negative test 
	  Given I send a GET request to "/pet" with status as "unavailable"
	  Then I must receive response code as 404
	  And I must receive response text as "Not Found"
	
	# USER	
	#4
	Scenario: Create an user
	  Given I send POST user request to "/user/createWithList" with requestbody from "createuserdata.json"
	  Then I must receive response code as 200
	  And I must receive response text as "OK"
	
	#5
	Scenario: Update an user
	  Given I send PUT request to "/user" with username and requestbody from "updateuserdata.json"
	  Then I must receive response code as 200
	  And I must receive response text as "OK"
	
	#6
	Scenario: Get an user by username
	  Given I send a GET user request to "/user" with username 
	  Then I must receive response code as 200
	  And I must receive response text as "OK"
	
	