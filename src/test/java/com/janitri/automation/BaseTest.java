package com.janitri.automation;

import com.janitri.automation.config.TestConfig;
import com.janitri.automation.config.BrowserConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Base test class that handles browser setup and teardown
 * Implements common functionality for all test classes
 */
public class BaseTest {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    @BeforeMethod
    public void setUp() {
        // Setup Chrome WebDriver using WebDriverManager - let it auto-detect compatible version
        WebDriverManager.chromedriver().setup();
        
        // Configure Chrome options to handle permissions and notifications
        ChromeOptions options = new ChromeOptions();
        for (String argument : TestConfig.CHROME_ARGUMENTS) {
            options.addArguments(argument);
        }
        
        // Add minimal options to prevent conflicts
        options.addArguments("--no-first-run");
        options.addArguments("--no-default-browser-check");
        options.addArguments("--incognito");
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-plugins");
        options.addArguments("--disable-images");
        options.addArguments("--disable-javascript");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-software-rasterizer");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--remote-debugging-port=0");
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-backgrounding-occluded-windows");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-features=TranslateUI");
        options.addArguments("--disable-ipc-flooding-protection");
        
        // Try to find and use an available browser
        if (!configureAvailableBrowser(options)) {
            throw new RuntimeException("No compatible browser found. Please install Chrome, Vivaldi, Brave, or any Chromium-based browser.");
        }
        
        // Create WebDriver instance
        driver = new ChromeDriver(options);
        
        // Set timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestConfig.IMPLICIT_WAIT));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.PAGE_LOAD_TIMEOUT));
        
        // Create explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT));
        
        // Navigate to the test URL
        driver.get(TestConfig.BASE_URL);
    }
    
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    /**
     * Configure available browser automatically
     * @param options ChromeOptions to configure
     * @return true if browser is configured, false otherwise
     */
    private boolean configureAvailableBrowser(ChromeOptions options) {
        // Try Chrome first (most compatible with ChromeDriver)
        if (isChromeAvailable()) {
            return true; // Use default Chrome
        }
        
        // Try Vivaldi (user's default browser)
        if (isVivaldiAvailable()) {
            configureVivaldiOptions(options);
            return true;
        }
        
        // Try Brave
        if (isBraveAvailable()) {
            configureBraveOptions(options);
            return true;
        }
        
        // Try Opera
        if (isOperaAvailable()) {
            configureOperaOptions(options);
            return true;
        }
        
        return false; // No browser found
    }
    
    /**
     * Check if Vivaldi is available
     */
    private boolean isVivaldiAvailable() {
        String[] vivaldiPaths = {
            "C:\\Users\\visha\\AppData\\Local\\Vivaldi\\Application\\vivaldi.exe",
            "C:\\Program Files\\Vivaldi\\Application\\vivaldi.exe",
            "C:\\Program Files (x86)\\Vivaldi\\Application\\vivaldi.exe",
            "/usr/bin/vivaldi",
            "/usr/bin/vivaldi-stable",
            "/opt/vivaldi/vivaldi"
        };
        return checkBinaryExists(vivaldiPaths);
    }
    
    /**
     * Check if Chrome is available
     */
    private boolean isChromeAvailable() {
        String[] chromePaths = {
            "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe",
            "C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe",
            "/usr/bin/google-chrome",
            "/usr/bin/google-chrome-stable"
        };
        return checkBinaryExists(chromePaths);
    }
    

    
    /**
     * Check if Brave is available
     */
    private boolean isBraveAvailable() {
        String[] bravePaths = {
            "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe",
            "C:\\Program Files (x86)\\BraveSoftware\\Brave-Browser\\Application\\brave.exe",
            "/usr/bin/brave-browser",
            "/usr/bin/brave-browser-stable"
        };
        return checkBinaryExists(bravePaths);
    }
    
    /**
     * Check if Opera is available
     */
    private boolean isOperaAvailable() {
        String[] operaPaths = {
            "C:\\Program Files\\Opera\\launcher.exe",
            "C:\\Program Files (x86)\\Opera\\launcher.exe",
            "/usr/bin/opera",
            "/usr/bin/opera-stable"
        };
        return checkBinaryExists(operaPaths);
    }
    

    
    /**
     * Configure Brave options
     */
    private void configureBraveOptions(ChromeOptions options) {
        String[] bravePaths = {
            "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe",
            "C:\\Program Files (x86)\\BraveSoftware\\Brave-Browser\\Application\\brave.exe",
            "/usr/bin/brave-browser",
            "/usr/bin/brave-browser-stable"
        };
        
        for (String path : bravePaths) {
            if (new java.io.File(path).exists()) {
                options.setBinary(path);
                break;
            }
        }
    }
    
    /**
     * Configure Vivaldi options
     */
    private void configureVivaldiOptions(ChromeOptions options) {
        String[] vivaldiPaths = {
            "C:\\Users\\visha\\AppData\\Local\\Vivaldi\\Application\\vivaldi.exe",
            "C:\\Program Files\\Vivaldi\\Application\\vivaldi.exe",
            "C:\\Program Files (x86)\\Vivaldi\\Application\\vivaldi.exe",
            "/usr/bin/vivaldi",
            "/usr/bin/vivaldi-stable",
            "/opt/vivaldi/vivaldi"
        };
        
        for (String path : vivaldiPaths) {
            if (new java.io.File(path).exists()) {
                options.setBinary(path);
                break;
            }
        }
    }
    
    /**
     * Configure Opera options
     */
    private void configureOperaOptions(ChromeOptions options) {
        String[] operaPaths = {
            "C:\\Program Files\\Opera\\launcher.exe",
            "C:\\Program Files (x86)\\Opera\\launcher.exe",
            "/usr/bin/opera",
            "/usr/bin/opera-stable"
        };
        
        for (String path : operaPaths) {
            if (new java.io.File(path).exists()) {
                options.setBinary(path);
                break;
            }
        }
    }
    
    /**
     * Check if any of the provided binary paths exist
     * @param paths array of binary paths to check
     * @return true if any path exists, false otherwise
     */
    private boolean checkBinaryExists(String[] paths) {
        for (String path : paths) {
            if (new java.io.File(path).exists()) {
                return true;
            }
        }
        return false;
    }
} 