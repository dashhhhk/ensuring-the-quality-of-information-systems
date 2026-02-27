package org.example;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CartPage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        try {
            WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(@class, 'cart') or contains(@href, 'basket')]")
            ));
            cartIcon.click();
            System.out.println("[CartPage] Открыли корзину");

            wait.until(ExpectedConditions.urlContains("basket"));
        } catch (Exception e) {
            System.err.println("[CartPage] Ошибка при открытии корзины: " + e.getMessage());
            throw e;
        }
    }

    public boolean isProductInCart(String productName) {
        try {
            // 1. Переходим в корзину
            WebElement cartLink = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("/html/body/div[3]/header/nav/div[1]/div[2]/div[1]/div[2]/div[3]/a/span")));
            cartLink.click();

            // 2. Ждем загрузки корзины
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h1[contains(., 'Корзина') or contains(., 'Ваша корзина')]")));

            // 3. Проверяем наличие товара
            WebElement productInCart = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[@id=\"bx_1847241719_1713\"]/article/a")));

            return productInCart.isDisplayed();
        } catch (Exception e) {
            System.err.println("Ошибка при проверке корзины: " + e.getMessage());
            return false;
        }
    }
}