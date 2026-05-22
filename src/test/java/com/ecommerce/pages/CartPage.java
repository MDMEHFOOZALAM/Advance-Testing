package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import com.ecommerce.utils.WaitUtils;

/**
 * CartPage represents the shopping cart view where users review their selected items.
 */
public class CartPage {

    private WebDriver driver;

    // Locators
    private By checkoutBtn = By.cssSelector("[data-test='checkout']");
    private By continueShoppingBtn = By.id("continue-shopping");
    private By cartItems = By.className("cart_item");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Checks if a specific product is present in the cart.
     *
     * @param productName The name of the product to look for
     * @return true if found, false otherwise
     */
    public boolean isProductInCart(String productName) {
        List<WebElement> items = driver.findElements(cartItems);
        for (WebElement item : items) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Proceeds to the checkout flow.
     */
    public void clickCheckout() {
        WebElement checkout = WaitUtils.waitForElementClickable(driver, driver.findElement(checkoutBtn), 10);
        checkout.click();
    }
}
