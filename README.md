# Janitri Dashboard Login Page Automation

This project contains an automated test framework for the Janitri Dashboard login page using Java, Selenium WebDriver, and the Page Object Model (POM) design pattern.

## Project Overview

The automation framework is designed to test the login page functionality of the Janitri Dashboard at `https://dev-dash.janitri.in/`. The framework uses:

- **Java 11** as the programming language
- **Selenium WebDriver 4.15.0** for browser automation
- **TestNG 7.8.0** as the test runner
- **WebDriverManager 5.6.2** for automatic driver management
- **Page Object Model (POM)** design pattern for maintainable test code

## Project Structure

```
janitri-dashboard-automation/
├── src/
│   └── test/
│       └── java/
│           └── com/
│               └── janitri/
│                   └── automation/
│                       ├── BaseTest.java              # Base test class with browser setup
│                       ├── pages/
│                       │   └── LoginPage.java        # Page Object for login page
│                       └── tests/
│                           └── LoginPageTest.java    # Test scenarios
├── pom.xml                                          # Maven configuration
├── testng.xml                                       # TestNG configuration
└── README.md                                        # This file
```

## Features

### Browser Setup
- Automatic Chrome WebDriver setup using WebDriverManager
- Handles permission requests (notifications, popups)
- Maximized browser window
- Implicit and explicit waits for better reliability

### Page Object Model
- `LoginPage.java` contains all locators and methods for the login page
- Robust element locators using CSS selectors
- Comprehensive error handling for element interactions

### Test Scenarios
1. **testLoginButtonDisabledWhenFieldAreEmpty()** - Verifies login button is disabled when fields are empty
2. **testPasswordMaskedbutton()** - Tests password masking/unmasking toggle functionality
3. **testInvalidLoginShowErrorMsg()** - Tests error message display for invalid credentials
4. **testPageElementsPresence()** - Validates presence of all required page elements
5. **testRandomCredentialsLogin()** - Tests login with random credentials
6. **testLoginButtonStateWithValidFormat()** - Tests login button state with valid format credentials

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- **Any Chromium-based browser** (Chrome, Edge, Brave, Opera, etc.)
- Internet connection to access the test URL

## Setup Instructions

1. **Clone or download the project**
   ```bash
   git clone <repository-url>
   cd janitri-dashboard-automation
   ```

2. **Verify Java installation**
   ```bash
   java -version
   ```

3. **Verify Maven installation**
   ```bash
   mvn -version
   ```

## Running the Tests

### Option 1: Using Maven
```bash
# Run all tests
mvn clean test

# Run specific test class
mvn test -Dtest=LoginPageTest

# Run specific test method
mvn test -Dtest=LoginPageTest#testLoginButtonDisabledWhenFieldAreEmpty
```

### Option 2: Using TestNG XML
```bash
# Run using TestNG XML file
mvn test -DsuiteXmlFile=testng.xml
```

### Option 3: Using IDE
- Import the project as a Maven project in your IDE (IntelliJ IDEA, Eclipse, etc.)
- Right-click on `testng.xml` and select "Run as TestNG Suite"
- Or right-click on individual test methods to run specific tests

## Test Execution Details

### Browser Configuration
- **Browser**: Any Chromium-based browser (Chrome, Edge, Brave, Opera, etc.)
- **Window**: Maximized
- **Implicit Wait**: 10 seconds
- **Explicit Wait**: 10 seconds
- **URL**: https://dev-dash.janitri.in/

### Test Execution Flow
1. Browser opens and navigates to the login page
2. Each test method runs independently
3. Browser closes after each test method
4. Test results are displayed in the console

### Expected Test Results
- All tests should pass if the login page is accessible
- Error messages will be printed to console for invalid login attempts
- Page title and current URL information will be displayed

## Troubleshooting

### Common Issues

1. **ChromeDriver not found**
   - WebDriverManager will automatically download the appropriate ChromeDriver
   - Ensure any Chromium-based browser is installed (Chrome, Edge, Brave, Opera, etc.)

2. **Element not found errors**
   - The framework uses flexible CSS selectors to handle different page structures
   - If elements are not found, check if the page structure has changed

3. **Permission popups**
   - Chrome options are configured to handle common permission requests
   - If additional permissions appear, they may need manual handling

4. **Network connectivity**
   - Ensure stable internet connection to access the test URL
   - Check if the test URL is accessible from your network

### Debug Mode
To run tests in debug mode with slower execution:
```bash
mvn test -Dselenium.slowMo=1000
```

## Browser Compatibility

### **Supported Browsers:**
- **Google Chrome** (Recommended for this setup)
- **Brave Browser**
- **Opera** (Chromium-based)
- **Chromium** (open-source version)
- **Any other Chromium-based browser**

### **Not Supported:**
- Firefox (Gecko engine)
- Safari (WebKit engine)
- Internet Explorer

### **How to Use Different Browsers:**
The framework automatically detects and uses available Chromium-based browsers. You can also manually specify a browser:

```java
// In your test class
BrowserConfig.setBrowserType(BrowserConfig.BrowserType.VIVALDI); // For Vivaldi Browser
BrowserConfig.setBrowserType(BrowserConfig.BrowserType.BRAVE); // For Brave Browser
BrowserConfig.setBrowserType(BrowserConfig.BrowserType.OPERA); // For Opera
```
---
### **Happy Coding!❤️**

