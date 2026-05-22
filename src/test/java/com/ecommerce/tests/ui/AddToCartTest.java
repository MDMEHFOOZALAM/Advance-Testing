package com.ecommerce.tests.ui;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * AddToCartTest validates that users can successfully add items to their shopping cart.
 */
public class AddToCartTest extends BaseTest {

    @Test(description = "Verify user can add a product to the cart")
    public void testAddSingleProductToCart() {
        LoginPage loginPage = new LoginPage(getDriver());
        ProductsPage productsPage = new ProductsPage(getDriver());
        CartPage cartPage = new CartPage(getDriver());

        // Pre-condition: User must be logged in
        loginPage.loginAs("standard_user", "secret_sauce");

        // Action: Add a specific product to the cart
        String productName = "Sauce Labs Backpack";
        productsPage.addProductToCart(productName);

        // Verification 1: Check if the cart badge updated to '1'
        Assert.assertEquals(productsPage.getCartItemCount(), "1", "Cart badge count is incorrect.");

        // Action: Go to cart to verify the actual item is there
        productsPage.goToCart();

        // Verification 2: Check if the specific product name is listed in the cart
        Assert.assertTrue(cartPage.isProductInCart(productName), "Added product was not found in the cart.");
    }
}
