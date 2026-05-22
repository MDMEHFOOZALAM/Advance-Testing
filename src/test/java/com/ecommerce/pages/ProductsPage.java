package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import com.ecommerce.utils.WaitUtils;

/**
 * ProductsPage represents the main inventory page shown after a successful login.
 */
public class ProductsPage {

    private WebDriver driver;

    // Locators
    private By pageTitle = By.cssSelector(".title");
    private By inventoryItems = By.cssSelector(".inventory_item");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");
    private By sortDropdown = By.className("product_sort_container");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Verifies if the Products page is loaded.
     */
    public boolean isPageLoaded() {
        WebElement titleElement = WaitUtils.waitForElementVisible(driver, driver.findElement(pageTitle), 10);
        return titleElement.isDisplayed();
    }

    /**
     * Gets the title text of the page.
     */
    public String getPageTitleText() {
        return driver.findElement(pageTitle).getText();
    }

    /**
     * Adds a specific product to the cart by its name.
     *
     * @param productName Exact name of the product to add
     */
    public void addProductToCart(String productName) {
        // SauceDemo creates dynamic IDs for buttons like add-to-cart-sauce-labs-backpack
        // Here we find the generic add to cart button within the specific product block
        List<WebElement> products = driver.findElements(inventoryItems);
        for (WebElement product : products) {
            String name = product.findElement(By.className("inventory_item_name")).getText();
            if (name.equals(productName)) {
                // Find any button tag under this product that contains text "Add to cart"
                product.findElement(By.tagName("button")).click();
                break;
            }
        }
    }

    /**
     * Gets the number of items shown on the cart badge.
     */
    public String getCartItemCount() {
        try {
            return driver.findElement(cartBadge).getText();
        } catch (Exception e) {
            return "0"; // Badge is not present if cart is empty
        }
    }

    /**
     * Navigates to the Cart page.
     */
    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
}
