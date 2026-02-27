package org.example.ooo.search;

import org.example.SearchResultsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;


public class StenovaSearchTest {
    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver2\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();

        try {
            // Настройки браузера
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            // 1. Открываем сайт и принимаем куки
            driver.get("https://www.stenova.ru/");
            MainPage mainPage = new MainPage(driver);
            mainPage.acceptCookies();

            // 2. Выполняем поиск товара
            mainPage.searchForProduct("картина");

            // 3. Работаем с результатами поиска
            SearchResultsPage resultsPage = new SearchResultsPage(driver);



        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();

        }
    }
}