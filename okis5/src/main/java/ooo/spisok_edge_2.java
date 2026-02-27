package ooo;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class spisok_edge_2 {
    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "C:\\WebDriver2\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            driver.get("https://genshindrop.io/");

            WebElement element = driver.findElement(By.xpath("//*[@id=\"app\"]"));

            List<WebElement> elements = element.findElements(By.tagName("ul"));
            for (WebElement e : elements) {
                System.out.println(e.getText());
            }

            WebElement rollsLink = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div/main/section/div[3]/div/div[1]/div[2]"))
            );
            rollsLink.click();

        } finally {
            //driver.quit();
        }
    }
}