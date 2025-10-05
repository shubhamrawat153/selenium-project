# Selenium Java Maven TestNG Cucumber Project

This project is a test automation framework built using **Selenium WebDriver**, **Java**, **Maven**, **TestNG**, and **Cucumber**. 

## Prerequisites
- **Java**: Ensure you have Java (JDK 8 or higher) installed.
- **Maven**: Install Maven to manage dependencies and run tests.
- No need to manually set up **ChromeDriver**; this project uses **WebDriverManager** to automatically handle browser driver setup and versioning.

## Getting Started
1. Clone this repository to your local machine:
   ```bash
   git clone <repository-url>
   ```
2. Navigate to the project directory:
   ```bash
   cd <project-directory>
   ```
3. Ensure Maven is installed and configured on your system.

## Running Tests
To run the tests, use the following Maven command:
```bash
mvn test -Dbrowser=chrome
mvn test -DsuiteXmlFile=testng.xml -Dbrowser=chrome
```
- The `-Dbrowser=chrome` flag specifies the browser (currently supports Chrome).
- WebDriverManager automatically downloads and configures the appropriate ChromeDriver version.

## Project Structure
- **src/test/java**: Contains Java test classes and step definitions for Cucumber.
- **pom.xml**: Maven configuration file with all dependencies (Selenium, TestNG, Cucumber, WebDriverManager, etc.).

## Dependencies
- Selenium WebDriver
- TestNG
- Cucumber
- WebDriverManager
- Other supporting libraries (defined in `pom.xml`)

## Scope for Improvement
- **Parallel Execution**: Add support for running tests in parallel to reduce execution time.
- **Edited** Parallel Execution is also done
- **Environment Configuration**: Implement an `.env` file to manage environment-specific configurations (e.g., URLs, credentials).
