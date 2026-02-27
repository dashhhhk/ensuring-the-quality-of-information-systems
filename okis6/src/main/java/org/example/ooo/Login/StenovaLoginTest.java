package org.example.ooo.Login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;

public class StenovaLoginTest {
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

            // 2. Переходим на страницу авторизации
            authPage.clickUserIcon();

            // 3. Вводим учетные данные
            authPage.enterCredentials("89824851381", "qwerty12");

            // 4. Проверяем результат авторизации
            LoginResultPage authResults = new LoginResultPage(driver);
            if (authResults.isLoginSuccessful()) {
                System.out.println("авторизовались");
            } else if (authResults.isErrorDisplayed()) {
                System.out.println("не авторизовались");
            } else {
                System.out.println("хзp");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //driver.quit();
        }
    }
}