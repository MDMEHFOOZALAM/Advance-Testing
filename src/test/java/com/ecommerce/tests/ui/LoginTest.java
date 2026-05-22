package com.ecommerce.tests.ui;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import com.ecommerce.utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * LoginTest validates the authentication functionality using Data-Driven Testing.
 */
public class LoginTest extends BaseTest {

    /**
     * DataProvider reads credentials from our Excel file.
     * This allows us to run the same test multiple times with different data
     * without duplicating the code.
     */
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        // Path to our test data Excel file
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        // Initialize the utility with our file and specific sheet
        ExcelUtils.setExcelFile(excelPath, "LoginData");
        // Return all the data rows to TestNG
        return ExcelUtils.getSheetData();
    }

    /**
     * Tests successful login using valid credentials.
     * Hardcoded for simplicity, but could also use DataProvider.
     */
    @Test(description = "Verify successful login with standard user")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        ProductsPage productsPage = new ProductsPage(getDriver());

        // Perform login
        loginPage.loginAs("standard_user", "secret_sauce");

        // Verify successful login by checking if the Products page title is visible
        Assert.assertTrue(productsPage.isPageLoaded(), "Products page did not load after valid login.");
        Assert.assertEquals(productsPage.getPageTitleText(), "Products", "Page title does not match.");
    }

    /**
     * Tests failed login scenarios using DataProvider.
     * TestNG will execute this method automatically for every row of data we provide.
     */
    @Test(description = "Verify login with invalid credentials", dataProvider = "loginData")
    public void testInvalidLogin(String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(getDriver());

        // We only test negative scenarios if the expected error is not empty in our Excel sheet
        if (expectedError != null && !expectedError.isEmpty()) {
            loginPage.loginAs(username, password);

            // Verify that an error message appeared
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message was not displayed for invalid login.");

            // Verify that the exact error message matches our expectation
            Assert.assertTrue(loginPage.getErrorMessageText().contains(expectedError),
                    "Expected error containing [" + expectedError + "] but got [" + loginPage.getErrorMessageText() + "]");
        }
    }
}
