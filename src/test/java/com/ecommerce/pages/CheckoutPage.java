package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.ecommerce.utils.WaitUtils;

/**
 * CheckoutPage handles the multi-step checkout process.
 */
public class CheckoutPage {

    private WebDriver driver;

    // Locators - Step 1: Personal Info
    private By firstNameInput = By.id("first-name");
    private By lastNameInput = By.id("last-name");
    private By zipCodeInput = By.id("postal-code");
    private By continueBtn = By.id("continue");

    // Locators - Step 2: Overview
    private By finishBtn = By.id("finish");
    private By summarySubtotalLabel = By.className("summary_subtotal_label");

    // Locators - Step 3: Complete
    private By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Fills out the personal information form.
     */
    public void enterPersonalInfo(String firstName, String lastName, String zipCode) {
        WebElement firstNameEl = WaitUtils.waitForElementVisible(driver, driver.findElement(firstNameInput), 10);
        firstNameEl.sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(zipCodeInput).sendKeys(zipCode);
    }

    /**
     * Clicks continue to go to the overview step.
     */
    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    /**
     * Completes the first step of checkout.
     */
    public void submitPersonalInfo(String firstName, String lastName, String zipCode) {
        enterPersonalInfo(firstName, lastName, zipCode);
        clickContinue();
    }

    /**
     * Clicks the finish button to place the order.
     */
    public void clickFinish() {
        WebElement finish = WaitUtils.waitForElementClickable(driver, driver.findElement(finishBtn), 10);
        finish.click();
    }

    /**
     * Gets the success message after placing an order.
     */
    public String getOrderSuccessMessage() {
        WebElement header = WaitUtils.waitForElementVisible(driver, driver.findElement(completeHeader), 10);
        return header.getText();
    }
}
