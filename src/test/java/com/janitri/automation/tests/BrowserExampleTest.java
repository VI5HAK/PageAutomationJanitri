package com.janitri.automation.tests;

import com.janitri.automation.BaseTest;
import com.janitri.automation.config.BrowserConfig;
import com.janitri.automation.pages.LoginPage;
import com.janitri.automation.utils.TestUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Example test class showing how to use different browsers
 * This demonstrates browser switching capabilities
 */
public class BrowserExampleTest extends BaseTest {
    
    @Test(description = "Test with Vivaldi browser (user's default)")
    public void testWithVivaldi() {
        // Check if Vivaldi is available
        if (BrowserConfig.isBrowserAvailable(BrowserConfig.BrowserType.VIVALDI)) {
            BrowserConfig.setBrowserType(BrowserConfig.BrowserType.VIVALDI);
            
            LoginPage loginPage = new LoginPage(driver);
            
            // Verify page elements are present
            Assert.assertTrue(loginPage.isUserIdInputPresent(), "User ID input field should be present");
            Assert.assertTrue(loginPage.isPasswordInputPresent(), "Password input field should be present");
            
            TestUtils.printTestInfo("Testing with Vivaldi browser");
        } else {
            TestUtils.printTestError("Vivaldi browser is not available on this system");
            // Skip test if Vivaldi is not available
            Assert.fail("Vivaldi browser is not available on this system");
        }
    }
    
    @Test(description = "Test with Chrome browser (default)")
    public void testWithChrome() {
        // Chrome is the default browser
        BrowserConfig.setBrowserType(BrowserConfig.BrowserType.CHROME);
        
        LoginPage loginPage = new LoginPage(driver);
        
        // Verify page elements are present
        Assert.assertTrue(loginPage.isUserIdInputPresent(), "User ID input field should be present");
        Assert.assertTrue(loginPage.isPasswordInputPresent(), "Password input field should be present");
        
        TestUtils.printTestInfo("Testing with Chrome browser");
    }
    

    
    @Test(description = "Test with Brave browser")
    public void testWithBrave() {
        // Check if Brave is available
        if (BrowserConfig.isBrowserAvailable(BrowserConfig.BrowserType.BRAVE)) {
            BrowserConfig.setBrowserType(BrowserConfig.BrowserType.BRAVE);
            
            LoginPage loginPage = new LoginPage(driver);
            
            // Verify page elements are present
            Assert.assertTrue(loginPage.isUserIdInputPresent(), "User ID input field should be present");
            Assert.assertTrue(loginPage.isPasswordInputPresent(), "Password input field should be present");
            
            TestUtils.printTestInfo("Testing with Brave browser");
        } else {
            TestUtils.printTestError("Brave browser is not available on this system");
            // Skip test if Brave is not available
            Assert.fail("Brave browser is not available on this system");
        }
    }
    
    @Test(description = "List available browsers")
    public void listAvailableBrowsers() {
        BrowserConfig.BrowserType[] availableBrowsers = BrowserConfig.getAvailableBrowsers();
        
        TestUtils.printTestInfo("Available browsers on this system:");
        for (BrowserConfig.BrowserType browser : availableBrowsers) {
            TestUtils.printTestInfo("- " + browser.name());
        }
        
        // At least Chrome should be available
        Assert.assertTrue(availableBrowsers.length > 0, "At least one browser should be available");
    }
} 