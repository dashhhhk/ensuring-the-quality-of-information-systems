package ooo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class open_edge_2 {
    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver2\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        driver.get("https://genshindrop.io/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //явное ожидание


        String pageTitle = driver.getTitle();
        System.out.println("Заголовок сайта: " + pageTitle);

        //driver.quit();
    }
}


