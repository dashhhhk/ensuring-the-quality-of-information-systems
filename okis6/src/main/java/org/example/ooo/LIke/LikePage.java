package org.example.ooo.LIke;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LikePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final JavascriptExecutor js;

    public LikePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    public void acceptCookies() {
        try {
            WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(., 'Принять') or contains(@class, 'cookie')]")
            ));
            cookieBtn.click();
        } catch (TimeoutException e) {
            System.out.println("Баннер куки не найден или уже принят");
        }
    }

    public void scrollAndClick(String xpath) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath(xpath)
            ));
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            Thread.sleep(500); // Небольшая пауза после прокрутки
            element.click();
            System.out.println("Нажали на элемент " + xpath);
        } catch (Exception e) {
            System.err.println("Ошибка при клике на элемент " + e.getMessage());
        }
    }
}