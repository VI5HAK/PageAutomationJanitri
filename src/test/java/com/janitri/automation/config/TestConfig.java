package com.janitri.automation.config;

/**
 * Configuration class containing test constants and configuration values
 */
public class TestConfig {
    
    // Test URLs
    public static final String BASE_URL = "https://dev-dash.janitri.in/";
    
    // Timeouts (in seconds)
    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 10;
    public static final int PAGE_LOAD_TIMEOUT = 30;
    
    // Browser configuration
    public static final String BROWSER_NAME = "chrome";
    public static final boolean HEADLESS = false;
    public static final boolean MAXIMIZE = true;
    
    // Browser binary paths (uncomment and modify as needed)
    // public static final String EDGE_BINARY_PATH = "C:\\Program Files\\Microsoft\\Edge\\Application\\msedge.exe";
    // public static final String BRAVE_BINARY_PATH = "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe";
    // public static final String OPERA_BINARY_PATH = "C:\\Program Files\\Opera\\launcher.exe";
    
    // Test data
    public static final String INVALID_USER_ID = "invaliduser";
    public static final String INVALID_PASSWORD = "invalidpassword";
    public static final String TEST_USER_ID = "testuser";
    public static final String TEST_PASSWORD = "testpass";
    
    // CSS Selectors (fallback selectors for different page structures)
    public static final String[] USER_ID_SELECTORS = {
        "input[type='text']",
        "input[placeholder*='user']",
        "input[placeholder*='User']",
        "input[name*='user']",
        "input[id*='user']",
        "input[data-testid*='user']"
    };
    
    public static final String[] PASSWORD_SELECTORS = {
        "input[type='password']",
        "input[placeholder*='password']",
        "input[placeholder*='Password']",
        "input[name*='password']",
        "input[id*='password']",
        "input[data-testid*='password']"
    };
    
    public static final String[] LOGIN_BUTTON_SELECTORS = {
        "button[type='submit']",
        "input[type='submit']",
        ".login-btn",
        "#login-btn",
        "button:contains('Login')",
        "button:contains('Sign In')"
    };
    
    public static final String[] PASSWORD_TOGGLE_SELECTORS = {
        "button[aria-label*='password']",
        "button[title*='password']",
        ".password-toggle",
        ".eye-icon",
        "svg[data-icon='eye']",
        "svg[data-icon='eye-slash']",
        "i[class*='eye']"
    };
    
    public static final String[] ERROR_MESSAGE_SELECTORS = {
        ".error-message",
        ".alert",
        ".alert-danger",
        ".error",
        "[role='alert']",
        ".message-error",
        ".notification-error"
    };
    
    // Test messages
    public static final String LOGIN_BUTTON_DISABLED_MESSAGE = "Login button should be disabled when fields are empty";
    public static final String PASSWORD_MASKED_MESSAGE = "Password should be initially masked";
    public static final String PASSWORD_VISIBLE_MESSAGE = "Password should be visible after toggle";
    public static final String ERROR_MESSAGE_DISPLAYED = "Error message should be displayed for invalid login";
    public static final String ELEMENT_PRESENT_MESSAGE = "Element should be present on the page";
    
    // Chrome options
    public static final String[] CHROME_ARGUMENTS = {
        "--start-maximized",
        "--disable-notifications",
        "--disable-popup-blocking",
        "--disable-infobars",
        "--disable-extensions",
        "--no-sandbox",
        "--disable-dev-shm-usage"
    };
} 