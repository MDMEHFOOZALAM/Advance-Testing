package com.ecommerce.tests.ui;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.CheckoutPage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * CheckoutTest validates the End-to-End (E2E) flow from logging in to placing an order.
 */
public class CheckoutTest extends BaseTest {

    @Test(description = "Verify complete checkout process (End-to-End)")
    public void testSuccessfulCheckout() {
        LoginPage loginPage = new LoginPage(getDriver());
        ProductsPage productsPage = new ProductsPage(getDriver());
        CartPage cartPage = new CartPage(getDriver());
        CheckoutPage checkoutPage = new CheckoutPage(getDriver());

        // 1. Login
        loginPage.loginAs("standard_user", "secret_sauce");

        // 2. Add product to cart
        productsPage.addProductToCart("Sauce Labs Fleece Jacket");
        productsPage.goToCart();

        // 3. Go to Checkout
        cartPage.clickCheckout();

        // 4. Fill personal info
        checkoutPage.submitPersonalInfo("John", "Doe", "12345");

        // 5. Finish order
        checkoutPage.clickFinish();

        // 6. Verification: Check if order success message is displayed
        String successMsg = checkoutPage.getOrderSuccessMessage();
        Assert.assertEquals(successMsg, "Thank you for your order!", "Checkout did not complete successfully.");
    }
}
