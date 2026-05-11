package com.loreal.test;

import com.loreal.pages.LoginPage;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginFunctionality() {
        LoginPage loginPage = new LoginPage(driver);

        // Attempt to login
        loginPage.login("standard_user", "secret_sauce");

        // Verify Products page is displayed
        String currentUrl = driver.getCurrentUrl();
        String pageTitle = driver.getTitle();
        Assert.assertTrue(currentUrl.contains("inventory") || pageTitle.contains("Products"), "Products page should be displayed");
    }
}
