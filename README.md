# QAAutomationAI - Java Selenium Quick Start

A quick start project for Java Selenium WebDriver automation testing with Maven, TestNG, and WebDriverManager.

## Prerequisites

- Java 20 or higher (project configured for Java 20)
- Maven 3.6 or higher
- Internet connection (for downloading dependencies and WebDriver binaries)

## Project Structure

```
QAAutomationAI/
├── pom.xml                                    # Maven configuration with dependencies
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/qaautomation/
│   │           └── utils/
│   │               └── DriverManager.java    # WebDriver management utility
│   └── test/
│       └── java/
│           └── com/qaautomation/
│               ├── base/
│               │   └── BaseTest.java         # Base test class with setup/teardown
│               └── tests/
│                   ├── GoogleSearchTest.java # Example Google search test
│                   └── ExampleTest.java      # Simple example test
└── README.md
```

## Features

- ✅ Maven-based project structure
- ✅ Selenium WebDriver 4.15.0
- ✅ WebDriverManager for automatic driver management
- ✅ TestNG for test framework
- ✅ Base test class for common setup/teardown
- ✅ Support for Chrome, Firefox, and Edge browsers
- ✅ Example tests demonstrating basic Selenium operations

## Setup

1. **Clone or navigate to the project directory:**
   ```bash
   cd QAAutomationAI
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Run tests:**
   ```bash
   mvn test
   ```

## Running Tests

### Run all tests:
```bash
mvn test
```

### Run a specific test class:
```bash
mvn test -Dtest=GoogleSearchTest
```

### Run a specific test method:
```bash
mvn test -Dtest=ExampleTest#testNavigateToExample
```

### Run tests with a specific browser:
```bash
mvn test -Dbrowser=chrome    # Default
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Run in headless mode:
Edit `DriverManager.java` and uncomment the headless option:
```java
chromeOptions.addArguments("--headless");
```

## Browser Support

The project supports the following browsers:
- **Chrome** (default)
- **Firefox**
- **Edge**

WebDriverManager automatically downloads and manages the appropriate driver binaries.

## Example Tests

### GoogleSearchTest
Demonstrates:
- Navigating to a website
- Finding elements
- Entering text
- Clicking buttons
- Waiting for elements
- Assertions

### ExampleTest
A simple test showing:
- Basic navigation
- Element verification
- Text assertions

## Creating Your Own Tests

1. Create a new test class in `src/test/java/com/qaautomation/tests/`
2. Extend `BaseTest` class
3. Write your test methods annotated with `@Test`

Example:
```java
package com.qaautomation.tests;

import com.qaautomation.base.BaseTest;
import org.testng.annotations.Test;
import org.testng.Assert;

public class MyTest extends BaseTest {
    @Test
    public void myTest() {
        driver.get("https://example.com");
        Assert.assertEquals(driver.getTitle(), "Example Domain");
        // Your test code here
    }
}
```

## Dependencies

- **Selenium Java**: 4.15.0
- **WebDriverManager**: 5.6.2 (automatic driver management)
- **TestNG**: 7.8.0 (testing framework)

## Troubleshooting

### Driver issues:
WebDriverManager should automatically handle driver downloads. If you encounter issues:
- Ensure you have internet connectivity
- Check your firewall settings
- Verify Java version (20+)

### Browser not found:
- Ensure the browser is installed on your system
- For Chrome: Check Chrome version compatibility
- For Firefox: Check Firefox version compatibility

## Next Steps

- Add Page Object Model (POM) pattern
- Add screenshot capture on test failure
- Add test reporting (Allure, ExtentReports)
- Add data-driven testing
- Add parallel test execution
- Add CI/CD integration

## License

This project is open source and available for educational purposes.
