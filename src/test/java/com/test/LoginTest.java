package com.loreal.test;

import base.BaseTest;
import com.loreal.pages.LoginPage;
import com.loreal.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginAndVerifyProductPage() {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);

        // Perform login action
        loginPage.login("standard_user", "secret_sauce");

        // Verify Products page is displayed
        Assert.assertTrue(productPage.isProductPageDisplayed(), "Products page should be displayed");

        // Verify at least one inventory item is displayed
        Assert.assertTrue(productPage.isInventoryItemDisplayed(), "At least one inventory item should be displayed");
    }
}
