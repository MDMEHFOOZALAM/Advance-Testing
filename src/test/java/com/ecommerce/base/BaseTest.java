package com.ecommerce.base;

import com.ecommerce.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * BaseTest is the foundation of our UI tests.
 * All test classes will extend this class. It manages the WebDriver setup and teardown.
 */
public class BaseTest {

    // ThreadLocal ensures that each test thread gets its own instance of WebDriver
    // This is crucial for parallel execution to avoid browser sessions clashing.
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    /**
     * Retrieves the WebDriver instance for the current thread.
     *
     * @return WebDriver instance
     */
    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    /**
     * @BeforeMethod runs before every single test method.
     * We initialize the browser, maximize it, and navigate to the starting URL here.
     */
    @BeforeMethod
    public void setUp() {
        // Fetch properties from our config.properties file
        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("url");

        if (browser.equalsIgnoreCase("chrome")) {
            // Setup Chrome options (e.g., handling popups, headless mode if needed)
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");
            // In headless environments, we must enable headless mode to prevent crashes
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");

            // Initialize ChromeDriver and set it to the ThreadLocal
            driverThreadLocal.set(new ChromeDriver(options));
        } else {
            throw new RuntimeException("Browser " + browser + " is not supported in this framework yet.");
        }

        // Get the driver for the current thread
        WebDriver driver = getDriver();

        // Apply implicit waits globally (waits for elements to appear before throwing exception)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Navigate to the test URL
        driver.get(url);
    }

    /**
     * @AfterMethod runs after every single test method completes, regardless of pass or fail.
     * This is where we clean up and close the browser.
     */
    @AfterMethod
    public void tearDown() {
        WebDriver driver = getDriver();
        if (driver != null) {
            // Quit the browser and close all associated windows
            driver.quit();
            // Remove the instance from ThreadLocal to free up memory
            driverThreadLocal.remove();
        }
    }
}
