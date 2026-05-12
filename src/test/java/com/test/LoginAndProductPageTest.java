package com.loreal.test;

import base.BaseTest;
import com.loreal.pages.LoginPage;
import com.loreal.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAndProductPageTest extends BaseTest {

    @Test
    public void verifyLoginAndProductPageNavigation() {
        // Instantiate Page Objects
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);

        // Perform login action
        loginPage.login("standard_user", "secret_sauce");

        // Validate successful login by checking the product page display
        Assert.assertTrue(productPage.isProductPageDisplayed(), "Product page should be displayed after successful login");

        // Validate presence of inventory item to ensure page is fully loaded and products are displayed
        Assert.assertTrue(productPage.isInventoryItemDisplayed(), "Inventory items should be displayed on the product page");
    }
}
