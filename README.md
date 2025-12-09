# AmazonBDD Cucumber Project

This project automates Amazon login, product search, add to cart, and cart verification using Java, Maven, Selenium WebDriver, and Cucumber BDD.

## Setup
1. Install Java (JDK 8+)
2. Install Maven
3. Install Chrome browser
4. Download ChromeDriver and add it to your PATH
5. Update `StepDefinitions.java` with your Amazon credentials

## How to Run
1. Open a terminal in the project folder
2. Run:
   ```
   mvn test
   ```

## Project Structure
- `pom.xml`: Maven dependencies
- `src/test/resources/amazon.feature`: Cucumber feature file
- `src/test/java/StepDefinitions.java`: Step definitions
- `src/test/java/TestRunner.java`: JUnit test runner

## Notes
- This is a demo. Use test credentials, not your real Amazon account.
- You may need to update selectors if Amazon changes its UI.
