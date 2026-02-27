package org.example.ooo.Login;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoginResultPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginResultPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isLoginSuccessful() {
        try {
            WebElement userMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'user-menu') or contains(@class, 'account')]")
            ));
            return userMenu.isDisplayed();
        } catch (Exception e) {
            System.err.println("проверка косяков: " + e.getMessage());
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'error') and contains(., 'неверный')]")
            ));
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            System.out.println("хз");
            return false;
        }
    }
}