package com.ecommerce.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * WaitUtils class contains reusable methods to handle various synchronization needs.
 * It uses Explicit Waits to pause the execution until a certain condition is met.
 */
public class WaitUtils {

    /**
     * Waits until the element is visible on the web page.
     * Useful when checking if a text or button has loaded.
     *
     * @param driver     WebDriver instance
     * @param element    The WebElement to wait for
     * @param timeoutSec Maximum time to wait in seconds
     * @return The visible WebElement
     */
    public static WebElement waitForElementVisible(WebDriver driver, WebElement element, int timeoutSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSec));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Waits until the element is clickable.
     * This is useful before clicking buttons or links that might be disabled initially.
     *
     * @param driver     WebDriver instance
     * @param element    The WebElement to wait for
     * @param timeoutSec Maximum time to wait in seconds
     * @return The clickable WebElement
     */
    public static WebElement waitForElementClickable(WebDriver driver, WebElement element, int timeoutSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSec));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Waits for an alert to be present on the page and returns it.
     *
     * @param driver     WebDriver instance
     * @param timeoutSec Maximum time to wait in seconds
     */
    public static void waitForAlert(WebDriver driver, int timeoutSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSec));
        wait.until(ExpectedConditions.alertIsPresent());
    }
}
