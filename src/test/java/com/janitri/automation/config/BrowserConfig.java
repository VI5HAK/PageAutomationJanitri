package com.janitri.automation.config;

import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Browser configuration class for supporting multiple Chromium-based browsers
 */
public class BrowserConfig {
    
    // Browser types
    public enum BrowserType {
        VIVALDI,
        CHROME,
        BRAVE,
        OPERA,
        CHROMIUM
    }
    
    // Default browser type
    private static BrowserType currentBrowser = BrowserType.CHROME;
    
    /**
     * Set the browser type to use
     * @param browserType the browser type to use
     */
    public static void setBrowserType(BrowserType browserType) {
        currentBrowser = browserType;
    }
    
    /**
     * Get the current browser type
     * @return the current browser type
     */
    public static BrowserType getCurrentBrowser() {
        return currentBrowser;
    }
    
    /**
     * Configure Chrome options for the specified browser type
     * @param options ChromeOptions to configure
     */
    public static void configureBrowserOptions(ChromeOptions options) {
        switch (currentBrowser) {
            case VIVALDI:
                configureVivaldiOptions(options);
                break;
            case BRAVE:
                configureBraveOptions(options);
                break;
            case OPERA:
                configureOperaOptions(options);
                break;
            case CHROMIUM:
                configureChromiumOptions(options);
                break;
            case CHROME:
            default:
                // Use default Chrome configuration
                break;
        }
    }
    

    
    /**
     * Configure options for Vivaldi Browser
     * @param options ChromeOptions to configure
     */
    private static void configureVivaldiOptions(ChromeOptions options) {
        // Common Vivaldi binary paths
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
     * Configure options for Brave Browser
     * @param options ChromeOptions to configure
     */
    private static void configureBraveOptions(ChromeOptions options) {
        // Common Brave binary paths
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
     * Configure options for Opera Browser
     * @param options ChromeOptions to configure
     */
    private static void configureOperaOptions(ChromeOptions options) {
        // Common Opera binary paths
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
     * Configure options for Chromium
     * @param options ChromeOptions to configure
     */
    private static void configureChromiumOptions(ChromeOptions options) {
        // Common Chromium binary paths
        String[] chromiumPaths = {
            "/usr/bin/chromium",
            "/usr/bin/chromium-browser",
            "/snap/bin/chromium",
            "C:\\Program Files\\Chromium\\Application\\chrome.exe"
        };
        
        for (String path : chromiumPaths) {
            if (new java.io.File(path).exists()) {
                options.setBinary(path);
                break;
            }
        }
    }
    
    /**
     * Check if the specified browser is available
     * @param browserType the browser type to check
     * @return true if browser is available, false otherwise
     */
    public static boolean isBrowserAvailable(BrowserType browserType) {
        if (browserType == BrowserType.CHROME) {
            return true; // Chrome is always available with ChromeDriver
        }
        
        // Check if binary exists for other browsers
        switch (browserType) {
            case VIVALDI:
                return checkBinaryExists(new String[]{
                    "C:\\Users\\visha\\AppData\\Local\\Vivaldi\\Application\\vivaldi.exe",
                    "C:\\Program Files\\Vivaldi\\Application\\vivaldi.exe",
                    "C:\\Program Files (x86)\\Vivaldi\\Application\\vivaldi.exe",
                    "/usr/bin/vivaldi",
                    "/usr/bin/vivaldi-stable",
                    "/opt/vivaldi/vivaldi"
                });
            case BRAVE:
                return checkBinaryExists(new String[]{
                    "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe",
                    "C:\\Program Files (x86)\\BraveSoftware\\Brave-Browser\\Application\\brave.exe",
                    "/usr/bin/brave-browser",
                    "/usr/bin/brave-browser-stable"
                });
            case OPERA:
                return checkBinaryExists(new String[]{
                    "C:\\Program Files\\Opera\\launcher.exe",
                    "C:\\Program Files (x86)\\Opera\\launcher.exe",
                    "/usr/bin/opera",
                    "/usr/bin/opera-stable"
                });
            case CHROMIUM:
                return checkBinaryExists(new String[]{
                    "/usr/bin/chromium",
                    "/usr/bin/chromium-browser",
                    "/snap/bin/chromium",
                    "C:\\Program Files\\Chromium\\Application\\chrome.exe"
                });
            default:
                return false;
        }
    }
    
    /**
     * Check if any of the provided binary paths exist
     * @param paths array of binary paths to check
     * @return true if any path exists, false otherwise
     */
    private static boolean checkBinaryExists(String[] paths) {
        for (String path : paths) {
            if (new java.io.File(path).exists()) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Get available browsers on the system
     * @return array of available browser types
     */
    public static BrowserType[] getAvailableBrowsers() {
        java.util.List<BrowserType> available = new java.util.ArrayList<>();
        
        for (BrowserType browser : BrowserType.values()) {
            if (isBrowserAvailable(browser)) {
                available.add(browser);
            }
        }
        
        return available.toArray(new BrowserType[0]);
    }
} 