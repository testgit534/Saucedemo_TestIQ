package com.loreal.test;

import com.loreal.pages.LoginPage;
import com.loreal.pages.ProductPage;
import base.BaseTest;
import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLoginAndProductPage() {
        LoginPage loginPage = new LoginPage(driver);

        // Valid login scenario
        loginPage.login("student", "Password123");
        Assert.assertFalse(loginPage.isErrorDisplayed(), "Error message should not be displayed on valid login");

        // Initialize product page to verify navigation to the product page
        ProductPage productPage = new ProductPage(driver);
        Assert.assertTrue(productPage.isProductPageDisplayed(), "Products page should be displayed");

        // Verify inventory item display
        Assert.assertTrue(productPage.isInventoryItemDisplayed(), "Inventory items should be displayed");

        // Invalid login scenario
        driver.navigate().back();
        loginPage.login("incorrectUser", "Password123");
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed on invalid login");

        // Locked out user scenario
        loginPage.login("lockedOutUser", "Password123");
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed for locked out user");

        // Empty username scenario
        loginPage.login("", "Password123");
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed for empty username");

        // Empty password scenario
        loginPage.login("student", "");
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed for empty password");
    }
}
