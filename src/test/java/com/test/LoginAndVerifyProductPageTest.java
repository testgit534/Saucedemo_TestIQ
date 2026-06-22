package com.loreal.test;

import base.BaseTest;
import com.loreal.pages.LoginPage;
import com.loreal.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAndVerifyProductPageTest extends BaseTest {

    @Test
    public void testLoginAndVerifyProductPage() {
        // Page Object Instance Initialization
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);

        // Executing Login Action
        loginPage.login("standard_user", "secret_sauce");

        // Verification - Check if Product Page is Displayed
        Assert.assertTrue(productPage.isProductPageDisplayed(), "Products page should be displayed");
    }
}
