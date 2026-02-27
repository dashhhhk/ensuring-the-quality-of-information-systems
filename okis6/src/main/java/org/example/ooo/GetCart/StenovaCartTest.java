package org.example.ooo.GetCart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class StenovaCartTest {
    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver2\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();


        try {
            // Настройки
            driver.manage().window().maximize();

            // 1. Открываем сайт
            driver.get("https://www.stenova.ru/");

            // 2. Работаем с главной страницей
            MainPage mainPage = new MainPage(driver);
            mainPage.acceptCookies();

            // 3. Открываем каталог
            mainPage.scrollAndClick("/html/body/div[3]/main/div/section[3]/div[2]/a");

            // 4. Выбираем категорию "Спальня"
            mainPage.scrollAndClick("//*[@id=\"bx_1847241719_1713\"]/article/a");

            // 5. Добавляем первый товар в корзину
            mainPage.addProductDirectly("/html/body/div[3]/main/div/div[2]/div/article[1]/div[2]/button");


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //driver.quit();
        }
    }
}