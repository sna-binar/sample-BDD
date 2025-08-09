package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SecurePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By logoutButton = By.cssSelector("a.button"); // Adjust selector if needed
    private By alertMessage = By.id("flash");

    public SecurePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));
        driver.findElement(logoutButton).click();
    }

    public String getAlertMessage() {
        return driver.findElement(alertMessage).getText();
    }
}