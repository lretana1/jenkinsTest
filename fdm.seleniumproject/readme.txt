Selenium Project: Bank of America
-Makes use of javascript executor to scroll as well as for loops and dynamic xpaths with some concatenation

------------Running Tests-------------------
Run tests under src/test/java/runner/CucumberRunner.java

To begin tests right click the runner file and Run As Junit test

------------ Included features/scenarios--------------
-Search Nearest Branch Feature
	-Scenario 1: Verify the ability to open nearest branch detail
	-Scenario 2: Verify the ability to check Financial Center Services dropdown
-Sign in Feature
	-Scenario 1: User cannot log in with invalid credentials
	-Scenario 2: User cannot log in with empty credentials
-View Credit Cards Feature
	-Scenario 1: Verify ability to view all credit card
	-Scenario 2: Verify ability to view cards by filter

------------- Finding/Generating reports----------

This project can run both Cucumber and Allure generated reports. 

-To open cucumber reports go under
target/cucumber-report in the root directory. Right click the cucumber.html file and Open with "Web browser"

-To open Allure reports open the terminal and type "mvn allure:serve". The browser will open the report in a moment.
