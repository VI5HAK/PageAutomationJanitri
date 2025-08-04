package com.janitri.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Utility class containing helper methods for test operations
 */
public class TestUtils {
    
    /**
     * Wait for element to be clickable
     * @param driver WebDriver instance
     * @param element WebElement to wait for
     * @param timeout timeout in seconds
     */
    public static void waitForElementToBeClickable(WebDriver driver, WebElement element, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    /**
     * Wait for element to be visible
     * @param driver WebDriver instance
     * @param element WebElement to wait for
     * @param timeout timeout in seconds
     */
    public static void waitForElementToBeVisible(WebDriver driver, WebElement element, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    /**
     * Wait for element to be present by locator
     * @param driver WebDriver instance
     * @param locator By locator
     * @param timeout timeout in seconds
     */
    public static void waitForElementToBePresent(WebDriver driver, By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    /**
     * Check if element is displayed with timeout
     * @param driver WebDriver instance
     * @param element WebElement to check
     * @param timeout timeout in seconds
     * @return true if element is displayed, false otherwise
     */
    public static boolean isElementDisplayed(WebDriver driver, WebElement element, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            wait.until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get element text safely
     * @param element WebElement to get text from
     * @return element text or empty string if not found
     */
    public static String getElementTextSafely(WebElement element) {
        try {
            return element.getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Get element attribute safely
     * @param element WebElement to get attribute from
     * @param attribute attribute name
     * @return attribute value or empty string if not found
     */
    public static String getElementAttributeSafely(WebElement element, String attribute) {
        try {
            return element.getAttribute(attribute);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Generate random string
     * @param length length of the random string
     * @return random string
     */
    public static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = (int) (Math.random() * chars.length());
            sb.append(chars.charAt(index));
        }
        return sb.toString();
    }
    
    /**
     * Sleep for specified milliseconds
     * @param milliseconds time to sleep in milliseconds
     */
    public static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Print test information
     * @param message message to print
     */
    public static void printTestInfo(String message) {
        System.out.println("[TEST INFO] " + message);
    }
    
    /**
     * Print test error
     * @param message error message to print
     */
    public static void printTestError(String message) {
        System.err.println("[TEST ERROR] " + message);
    }
} 