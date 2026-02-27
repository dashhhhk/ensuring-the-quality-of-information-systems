package ooo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class open_edge_1 {
    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver2\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        driver.get("https://armiyasushi.ru/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //явное ожидание
        wait.until(ExpectedConditions.titleContains("Армия Суши"));

        String pageTitle = driver.getTitle();
        System.out.println("Заголовок сайта: " + pageTitle);

        driver.quit();
    }
}