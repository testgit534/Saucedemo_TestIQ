package com.loreal.test;

import com.loreal.pages.LoginPage;
import com.loreal.pages.ProductPage;
import com.loreal.pages.InventoryPage;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EcommerceTest extends BaseTest {

    @Test
    public void testEcommerceWorkflow() {
        // Initializing page objects
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        // Step 1: Login
        loginPage.login("standard_user", "secret_sauce");

        // Assert login into product page
        Assert.assertTrue(productPage.isProductPageDisplayed(), "Product page should be displayed after login.");

        // Step 2: Verify Products are Displayed Correctly
        Assert.assertTrue(inventoryPage.getFirstProductName().contains("Sauce Labs Backpack"),
                "First product name should be Sauce Labs Backpack");
        Assert.assertTrue(inventoryPage.getFirstProductPrice().contains("$29.99"),
                "First product price should be $29.99");

        // Step 3: Sort By Name (A-Z)
        inventoryPage.selectSortOrder("Name (A to Z)");
        // Add verification for the sorted order
        Assert.assertTrue(inventoryPage.getFirstProductName().compareTo("Sauce Labs Backpack") <= 0,
                "Products should be sorted by name A-Z");

        // Step 4: Verify Sorting Options
        inventoryPage.selectSortOrder("Name (Z to A)");
        Assert.assertTrue(inventoryPage.getFirstProductName().compareTo("Test.allTheThings() T-Shirt (Red)") >= 0,
                "Products should be sorted by name Z-A");

        inventoryPage.selectSortOrder("Price (low to high)");
        Assert.assertTrue(inventoryPage.getFirstProductPrice().contains("$7.99"),
                "First product price should be $7.99 when sorted low to high");

        inventoryPage.selectSortOrder("Price (high to low)");
        Assert.assertTrue(inventoryPage.getFirstProductPrice().contains("$49.99"),
                "First product price should be $49.99 when sorted high to low");

        // Step 5: Navigate to product details
        inventoryPage.clickOnProduct();
        // Product page assertion goes here
        // Step 6: Test Invalid Login Attempts
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.isErrorDisplayed(), 
                "Error message should be displayed for locked out user");

        loginPage.login("", "secret_sauce");
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be displayed for empty username");

        loginPage.login("standard_user", "");
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be displayed for empty password");

        // Reset and verify sessions
        driver.navigate().refresh();
        Assert.assertTrue(productPage.isProductPageDisplayed(), "Session should persist after refresh.");
    }
}
