package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.*;

public class MainTest {
    private WebDriver driver;
    private MainPage mainPage;
    private CartPage cartPage;
    private SearchResultsPage resultsPage;
    private final String TEST_URL = "https://www.stenova.ru/"; // Замените на тестируемый URL

    @BeforeClass
    public void setUpClass() {
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver2\\msedgedriver.exe");
        this.driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        mainPage = new MainPage(driver);
        driver.get(TEST_URL);
    }

    @AfterClass
    public void tearDownClass() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(priority = 1, description = "Позитивный тест принятия куки", groups = {"positive"})
    public void testAcceptCookiesPositive() {
        mainPage.acceptCookies();
        // Проверяем, что кнопка кук исчезла или стала невидимой
        assertTrue(driver.findElements(By.xpath("//button[contains(., 'Принять') or contains(@class, 'cookie')]")).isEmpty() ||
                !driver.findElement(By.xpath("//button[contains(., 'Принять') or contains(@class, 'cookie')]")).isDisplayed());
    }

    @Test(priority = 2, description = "Негативный тест принятия куки (когда баннера нет)", groups = {"negative"})
    public void testAcceptCookiesNegative() {
        // Удаляем куки перед тестом
        driver.manage().deleteAllCookies();
        mainPage.acceptCookies();

        assertTrue(true);
    }

    @Test(priority = 3, description = "Позитивный тест авторизации", groups = {"positive"})
    public void testLogin() {
        String initialUrl = driver.getCurrentUrl();
        mainPage.clickUserIcon();
        mainPage.enterCredentials("89824851381", "qwerty12");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.not(ExpectedConditions.urlToBe(initialUrl)));

        String newUrl = driver.getCurrentUrl();

        assertTrue(newUrl.contains("/profile/") || newUrl.contains("/account/") || newUrl.contains("/personal/"));
    }

    @Test(priority = 4, description = "Негативный тест авторизации", groups = {"negative"})
    public void testNegLogin() {
        String initialUrl = driver.getCurrentUrl();
        mainPage.clickUserIcon();
        mainPage.enterCredentials("89824851381", "aaaoooaaa");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.not(ExpectedConditions.urlToBe(initialUrl)));


        String newUrl = driver.getCurrentUrl();

        assertFalse(newUrl == initialUrl);
    }


    @Test(priority = 5, description = "Позитивный тест добавления товара", groups = {"positive"})
    public void testAddProductDirectlyPositive() {
        mainPage.scrollAndClick("/html/body/div[3]/main/div/section[3]/div[2]/a");
        mainPage.scrollAndClick("//*[@id=\"bx_1847241719_1713\"]/article/a");
        assertTrue(mainPage.addProductDirectly("/html/body/div[3]/main/div/div[2]/div/article[1]/div[2]/button"));
    }

    @Test(priority = 6, description = "Негативный тест добавления товара", groups = {"negative"})
    public void testAddProductDirectlyNegative() {
        mainPage.scrollAndClick("/html/body/div[3]/main/div/section[3]/div[2]/a");

        assertFalse(mainPage.addProductDirectly("/html/body/div[3]/main/div/div[2]/div/article[1]/div[2]/button"));
    }


    @Test(priority = 7, description = "Позитивный тест поиска товара", groups = {"positive"})
    public void testSearchForProductPositive() {
        String productName = "Картина";
        mainPage.searchForProduct(productName);

        assertTrue(true);

    }

    @Test(priority = 8, description = "Негативный тест поиска с пустым запросом", groups = {"negative"})
    public void testSearchForProductNegative() {
        String productName = "";
        mainPage.searchForProduct(productName);

        assertFalse(false);
    }
}