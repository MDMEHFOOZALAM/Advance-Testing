package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage implements the Page Object Model (POM) design pattern.
 * It contains the locators and actions specific to the SauceDemo Login Page.
 * By keeping locators and methods here, we make our tests cleaner and easier to maintain.
 */
public class LoginPage {

    private WebDriver driver;

    // 1. Locators: Find elements on the page using By strategies
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginBtn = By.id("login-button");
    private By errorMsg = By.cssSelector("h3[data-test='error']");

    // 2. Constructor: Passes the WebDriver from the test to this page
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // 3. Page Actions: Methods that interact with the page

    /**
     * Enters username in the login form.
     */
    public void enterUsername(String username) {
        driver.findElement(usernameInput).clear();
        driver.findElement(usernameInput).sendKeys(username);
    }

    /**
     * Enters password in the login form.
     */
    public void enterPassword(String password) {
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }

    /**
     * Clicks the login button.
     */
    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    /**
     * Higher-level method to perform a complete login action in one go.
     *
     * @param username The username to login with
     * @param password The password to login with
     */
    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Checks if the error message is displayed (used for negative testing).
     *
     * @return boolean true if displayed, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        return driver.findElements(errorMsg).size() > 0;
    }

    /**
     * Gets the text of the error message for validation.
     *
     * @return String containing the error text
     */
    public String getErrorMessageText() {
        return driver.findElement(errorMsg).getText();
    }
}
