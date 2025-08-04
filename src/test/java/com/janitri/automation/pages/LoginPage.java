package com.janitri.automation.pages;

import com.janitri.automation.config.TestConfig;
import com.janitri.automation.utils.TestUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object class for the Janitri Dashboard Login Page
 * Contains all locators and methods related to the login page
 */
public class LoginPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Page locators - using actual page selectors
    @FindBy(css = "#formEmail")
    private WebElement userIdInput;
    
    @FindBy(css = "#formPassword")
    private WebElement passwordInput;
    
    @FindBy(css = ".login-button")
    private WebElement loginButton;
    
    // Password visibility toggle - not present on this page
    @FindBy(css = "button[aria-label*='password'], button[title*='password'], .password-toggle, .eye-icon")
    private WebElement passwordVisibilityToggle;
    
    // Error message - might appear in different ways
    @FindBy(css = ".error-message, .alert, .alert-danger, .error, [role='alert'], .toast, .notification")
    private WebElement errorMessage;
    
    @FindBy(css = "h1, h2, .title, .page-title")
    private WebElement pageTitle;
    
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT));
        PageFactory.initElements(driver, this);
    }
    
    // Page methods
    
    /**
     * Enter user ID in the user ID input field
     * @param userId the user ID to enter
     */
    public void enterUserId(String userId) {
        wait.until(ExpectedConditions.elementToBeClickable(userIdInput));
        userIdInput.clear();
        userIdInput.sendKeys(userId);
    }
    
    /**
     * Enter password in the password input field
     * @param password the password to enter
     */
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordInput));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }
    
    /**
     * Click the login button
     */
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }
    
    /**
     * Toggle password visibility (show/hide password)
     */
    public void togglePasswordVisibility() {
        wait.until(ExpectedConditions.elementToBeClickable(passwordVisibilityToggle));
        passwordVisibilityToggle.click();
    }
    
    /**
     * Get the current password input type
     * @return the type attribute value of password input
     */
    public String getPasswordInputType() {
        return passwordInput.getAttribute("type");
    }
    
    /**
     * Check if login button is enabled
     * @return true if login button is enabled, false otherwise
     */
    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }
    
    /**
     * Check if login button is disabled
     * @return true if login button is disabled, false otherwise
     */
    public boolean isLoginButtonDisabled() {
        return !loginButton.isEnabled();
    }
    
    /**
     * Get the error message text if present
     * @return the error message text, or empty string if not found
     */
    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Check if error message is displayed
     * @return true if error message is visible, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get the page title text
     * @return the page title text
     */
    public String getPageTitle() {
        try {
            return pageTitle.getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Check if user ID input field is present
     * @return true if user ID input is present, false otherwise
     */
    public boolean isUserIdInputPresent() {
        try {
            return userIdInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if password input field is present
     * @return true if password input is present, false otherwise
     */
    public boolean isPasswordInputPresent() {
        try {
            return passwordInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if password visibility toggle is present
     * @return true if password visibility toggle is present, false otherwise
     */
    public boolean isPasswordVisibilityTogglePresent() {
        try {
            return passwordVisibilityToggle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Clear all input fields
     */
    public void clearAllFields() {
        userIdInput.clear();
        passwordInput.clear();
    }
    
    /**
     * Get the current URL of the page
     * @return the current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
} 