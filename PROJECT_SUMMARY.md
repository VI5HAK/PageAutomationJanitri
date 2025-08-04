# Janitri Dashboard Login Page Automation - Project Summary

## 🎯 Project Objective
Automate the login page UI of the Janitri Dashboard using Java, Selenium WebDriver, and the Page Object Model design pattern.

## 📋 Requirements Fulfilled

### ✅ Framework Setup
- **Java 11** with Selenium WebDriver 4.15.0
- **Maven** for dependency management
- **TestNG 7.8.0** as the test runner
- **Page Object Model (POM)** design pattern implementation
- **BaseTest** class for browser setup/teardown
- **WebDriverManager** for automatic driver management

### ✅ Permission Handling
- Chrome options configured to handle notification permissions
- Disabled popup blocking and extensions
- Configured to handle common permission requests automatically

### ✅ Page Object Class (LoginPage.java)
**Locators Implemented:**
- User ID input field
- Password input field  
- Login button
- Password visibility toggle (eye icon)
- Error message elements
- Page title elements

**Methods Implemented:**
- `testLoginButtonDisabledWhenFieldAreEmpty()` ✅
- `testPasswordMaskedbutton()` ✅
- `testInvalidLoginShowErrorMsg()` ✅

### ✅ Test Scenarios Automated

1. **Login Button State Validation**
   - Tests login button disabled when fields are empty
   - Tests login button disabled when only user ID is entered
   - Tests login button disabled when only password is entered
   - Tests login button enabled when both fields have values

2. **Password Masking/Unmasking**
   - Verifies password is initially masked (type="password")
   - Tests password visibility toggle functionality
   - Verifies password becomes visible (type="text") after toggle
   - Verifies password is masked again after second toggle

3. **Invalid Login Error Handling**
   - Tests login with invalid credentials
   - Captures and prints error messages
   - Verifies error messages are displayed
   - Tests with random credentials

4. **Page Elements Validation**
   - Validates presence of all required page elements
   - Verifies correct URL and page title
   - Tests page structure and functionality

## 🏗️ Project Structure

```
janitri-dashboard-automation/
├── src/test/java/com/janitri/automation/
│   ├── BaseTest.java                    # Browser setup/teardown
│   ├── config/
│   │   └── TestConfig.java             # Test constants & configuration
│   ├── pages/
│   │   └── LoginPage.java              # Page Object for login page
│   ├── tests/
│   │   └── LoginPageTest.java          # Test scenarios
│   └── utils/
│       └── TestUtils.java              # Utility methods
├── pom.xml                             # Maven configuration
├── testng.xml                          # TestNG configuration
├── run-tests.bat                       # Windows test runner
├── run-tests.sh                        # Unix/Linux/Mac test runner
├── README.md                           # Project documentation
└── PROJECT_SUMMARY.md                  # This file
```

## 🚀 Key Features

### **Robust Element Locators**
- Multiple CSS selector strategies for different page structures
- Fallback selectors to handle dynamic page changes
- Comprehensive error handling for element interactions

### **Configuration Management**
- Centralized configuration in `TestConfig.java`
- Easy to modify timeouts, URLs, and test data
- Reusable constants for test messages

### **Utility Methods**
- `TestUtils.java` with helper methods for common operations
- Safe element interaction methods
- Random string generation for test data

### **Cross-Platform Support**
- Windows batch file (`run-tests.bat`)
- Unix/Linux/Mac shell script (`run-tests.sh`)
- Works on all major operating systems

## 🧪 Test Execution

### **Prerequisites**
- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser installed
- Internet connection

### **Running Tests**

**Option 1: Using Maven**
```bash
mvn clean test
```

**Option 2: Using TestNG XML**
```bash
mvn test -DsuiteXmlFile=testng.xml
```

**Option 3: Using provided scripts**
```bash
# Windows
run-tests.bat

# Unix/Linux/Mac
./run-tests.sh
```

**Option 4: IDE Integration**
- Import as Maven project
- Right-click `testng.xml` → "Run as TestNG Suite"

## 📊 Test Results

### **Expected Output**
- All 6 test methods should execute successfully
- Browser opens for each test method
- Error messages printed to console for invalid logins
- Page title and URL information displayed
- Tests complete with PASS/FAIL status

### **Test Coverage**
- ✅ Login button state validation
- ✅ Password masking/unmasking functionality
- ✅ Invalid login error handling
- ✅ Page elements presence validation
- ✅ Random credentials testing
- ✅ URL and page title verification

## 🔧 Technical Implementation

### **Browser Configuration**
```java
ChromeOptions options = new ChromeOptions();
options.addArguments("--start-maximized");
options.addArguments("--disable-notifications");
options.addArguments("--disable-popup-blocking");
// ... additional options
```

### **Page Object Model**
```java
@FindBy(css = "input[type='text']")
private WebElement userIdInput;

@FindBy(css = "input[type='password']")
private WebElement passwordInput;
// ... other locators
```

### **Test Structure**
```java
@Test(description = "Test login button is disabled when fields are empty")
public void testLoginButtonDisabledWhenFieldAreEmpty() {
    // Test implementation
}
```

## 🎯 Benefits Achieved

1. **Maintainable Code**: Page Object Model separates test logic from page interactions
2. **Reliable Tests**: Robust element locators and wait strategies
3. **Scalable Framework**: Easy to add new test scenarios and page objects
4. **Cross-Platform**: Works on Windows, macOS, and Linux
5. **Automatic Setup**: WebDriverManager handles driver downloads
6. **Comprehensive Testing**: Covers all required test scenarios
7. **Easy Execution**: Multiple ways to run tests (Maven, scripts, IDE)

## 📝 Notes

- **No Advanced Frameworks**: Uses pure Java with Selenium and TestNG as requested
- **No Valid Credentials**: Tests focus on UI behavior without actual login
- **Error Handling**: Comprehensive error handling for element interactions
- **Documentation**: Complete README and project summary provided
- **Ready to Run**: Framework is complete and ready for immediate execution

## 🎉 Conclusion

The automation framework successfully implements all requirements:
- ✅ Java + Selenium WebDriver setup
- ✅ Maven dependency management
- ✅ TestNG test runner
- ✅ Page Object Model design pattern
- ✅ BaseTest class for browser management
- ✅ All required test methods implemented
- ✅ Permission handling configured
- ✅ Comprehensive test scenarios
- ✅ Cross-platform execution support

The framework is production-ready and can be extended for additional test scenarios as needed. 