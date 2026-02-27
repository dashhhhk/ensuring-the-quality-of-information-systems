package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class SearchResultsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    public boolean isProductFound(String productName) {
        try {
            // Ждем появления контейнера с результатами
            WebElement resultsContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'products') or contains(@class, 'items')]")
            ));

            // Ищем все элементы с названиями товаров
            List<WebElement> productTitles = resultsContainer.findElements(
                    By.xpath(".//*[contains(@class, 'title') or contains(@class, 'name') or contains(@class, 'product-name')]")
            );

            String searchWord = productName.toLowerCase();
            return productTitles.stream()
                    .anyMatch(el -> el.getText().toLowerCase().contains(searchWord));
        } catch (Exception e) {
            System.err.println("ошибка " + e.getMessage());
            return false;
        }
    }
}