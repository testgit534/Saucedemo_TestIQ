package com.loreal.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By productTitle = By.className("title");
    private By inventoryItem = By.className("inventory_item");

    // Actions
    public boolean isProductPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).isDisplayed();
    }

    public boolean isInventoryItemDisplayed() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(inventoryItem)).isDisplayed();
    }
}
