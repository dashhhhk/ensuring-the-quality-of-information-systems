package org.example.ooo.search;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;



    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }


    public void acceptCookies() {
        try {
            // Ищем кнопку принятия куки через разные возможные локаторы
            WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class, 'cookie') and contains(., 'Принять')]")
            ));
            cookieBtn.click();
        } catch (TimeoutException e) {
            System.out.println("Cookie banner not found or already accepted");
        }
    }

    public void searchForProduct(String productName) {
        try {
            // 1. Находим основной контейнер
            WebElement header = driver.findElement(By.xpath("//header"));

            // 2. Ищем все кнопки в хедере
            List<WebElement> buttons = header.findElements(By.tagName("button"));

            // 3. Находим кнопку поиска (лупу)
            WebElement searchToggle = buttons.stream()
                    .filter(btn -> btn.getAttribute("class").contains("search"))
                    .findFirst()
                    .orElseThrow(() -> new NoSuchElementException("не нашли кнопку"));

            searchToggle.click();

            // 4. Находим поле ввода
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@class, 'search') and @type='text']")
            ));

            // 5. Вводим текст и нажимаем Enter
            searchInput.clear();
            searchInput.sendKeys(productName);
            searchInput.sendKeys(Keys.ENTER);

            System.out.println("искали " + productName);

        } catch (Exception e) {
            System.err.println("ошибка поиска " + e.getMessage());
            throw e;
        }
    }
}