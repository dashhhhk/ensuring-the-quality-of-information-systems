package org.example.ooo.LIke;

import org.example.ooo.Login.AuthPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class StenovaLiketest {
    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver2\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();

        try {
            // Настройки браузера
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            // 1. Открываем сайт и принимаем куки
            driver.get("https://www.stenova.ru/");
            AuthPage authPage = new AuthPage(driver);
            authPage.acceptCookies();
            // 2. Работаем с главной страницей
            LikePage likePage = new LikePage(driver);
            likePage.acceptCookies();


            likePage.scrollAndClick("//*[@id=\"bx_3218110189_78468\"]/a");

            // 4. Выбираем категорию "Спальня"
            likePage.scrollAndClick("/html/body/div[3]/main/div/div/div/div[3]/div/div/article[2]/a[2]/div[1]/div");

            // 5. Добавляем первый товар в корзину
            likePage.scrollAndClick("/html/body/div[3]/main/section[1]/div[3]/header/div/button[1]");

            likePage.scrollAndClick("/html/body/div[3]/header/nav/div[1]/div[2]/div[1]/div[2]/div[2]/a[1]");



        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //driver.quit();
        }
    }
}
