package org.example.ooo.Login;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class AuthPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public AuthPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void acceptCookies() {
        try {
            WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class, 'cookie') and contains(., 'Принять')]")
            ));
            cookieBtn.click();
        } catch (TimeoutException e) {
            System.out.println("Cookie banner not found");
        }
    }

    public void clickUserIcon() {
        try {
            WebElement userIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/div[3]/header/nav/div[1]/div[2]/div[1]/div[2]/div[3]/div/a")
            ));
            userIcon.click();
        } catch (Exception e) {
            throw e;
        }
    }

    public void enterCredentials(String login, String password) {
        try {
            // Локаторы нужно уточнить для конкретного сайта
            WebElement loginField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("/html/body/div[3]/main/div/div/form/div[2]/div[1]/div/label/input")
            ));
            WebElement passwordField = driver.findElement(
                    By.xpath("/html/body/div[3]/main/div/div/form/div[2]/div[2]/div[1]/label/input")
            );
            WebElement submitButton = driver.findElement(
                    By.xpath("/html/body/div[3]/main/div/div/form/div[3]/button")
            );

            loginField.clear();
            loginField.sendKeys(login);
            passwordField.clear();
            passwordField.sendKeys(password);
            submitButton.click();

        } catch (Exception e) {
            throw e;
        }
    }
}