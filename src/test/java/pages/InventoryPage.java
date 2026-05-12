package com.loreal.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By productSortDropdown = By.className("product_sort_container");
    private By inventoryItemLinks = By.cssSelector(".inventory_item .inventory_item_name");
    private By inventoryItemPrice = By.cssSelector(".inventory_item .inventory_item_price");
    private By nameDescAscOptions = By.cssSelector(".product_sort_container option");

    // Actions
    public void selectSortOrder(String sortOrder) {
        WebElement sortDropdown = wait.until(ExpectedConditions.elementToBeClickable(productSortDropdown));
        sortDropdown.click();
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(nameDescAscOptions));
        for (WebElement option : options) {
            if (option.getText().equals(sortOrder)) {
                option.click();
                break;
            }
        }
    }

    public String getFirstProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryItemLinks)).getText().trim();
    }

    public String getFirstProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryItemPrice)).getText().trim();
    }

    public void clickOnProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(inventoryItemLinks)).click();
    }
}
