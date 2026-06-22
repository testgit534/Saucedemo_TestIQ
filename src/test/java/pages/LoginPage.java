package com.loreal.pages;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By usernameXpath = By.xpath("//input[@id='username']");
    private By passwordXpath = By.xpath("//input[@id='password']");
    private By loginButtonXpath = By.xpath("//button[@id='submit']");
    private By errorMessage = By.xpath("//div[contains(@class, 'error')]");

    private WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void login(String username, String password) {
        WebElement user = findElement(usernameXpath);
        user.clear();
        user.sendKeys(username);

        WebElement pass = findElement(passwordXpath);
        pass.clear();
        pass.sendKeys(password);

        WebElement loginBtn = findElement(loginButtonXpath);
        loginBtn.click();
    }

    public String getErrorMessage() {
        return findElement(errorMessage).getText().trim();
    }

    public boolean isErrorDisplayed() {
        try {
            return findElement(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
